export async function onHookEvent(event, sdk) {
  if (event.event === "turn-complete") {
    sdk.tmux.sendKeys("tmux display-message '[MVP] Reminder: run mvn test' Enter");
  }
  if (event.event === "session-idle") {
    sdk.tmux.sendKeys("tmux display-message '[MVP] Next: $api-contract then $team split (DB/Query/Command/Review)' Enter");
  }
}
