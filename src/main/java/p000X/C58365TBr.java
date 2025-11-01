package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.TBr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58365TBr {
    public final ImmutableMap A00;
    public final ImmutableMap A01;

    public C58365TBr() {
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put("CHAT_HEAD_ANIMATION_EARLY_RETURN", "animation_early_return");
        builder.put("CHAT_HEAD_ANIMATION_CALLBACK_FAILED", "animation_callback_failed");
        builder.put("CHAT_HEAD_CLICK_BUBBLE_MINIMIZE_EVENT", "minimize");
        builder.put("CHAT_HEAD_CLICK_EMPTY_SPACE_MINIMIZE_EVENT", "minimize");
        builder.put("CHAT_HEAD_CLICK_HOME_BUTTON_MINIMIZE_EVENT", "minimize");
        builder.put("CHAT_HEAD_DISMISS_EVENT", "remove");
        builder.put("CHAT_HEAD_DROP_EVENT", "drop_oldest");
        builder.put("CHAT_HEAD_EXPAND_EVENT", "uncollapse");
        builder.put("CHAT_HEAD_FLAKY_UI_EVENT", "flaky_ui");
        String strA00 = AbstractC93724aA.A00(602);
        builder.put(strA00, "uncollapse");
        builder.put("CHAT_HEAD_NOTIFICATION_CLICK_EVENT", "pop");
        builder.put("CHAT_HEAD_OPEN_FROM_INBOX_EVENT", "uncollapse");
        builder.put("CHAT_HEAD_OPEN_IN_APP_EVENT", "uncollapse");
        String strA002 = AbstractC93724aA.A00(603);
        builder.put(strA002, "uncollapse");
        String strA003 = AbstractC93724aA.A00(604);
        builder.put(strA003, "uncollapse");
        builder.put("CHAT_HEAD_OPEN_FROM_SEARCH_EVENT", "uncollapse");
        String strA004 = AbstractC93724aA.A00(605);
        builder.put(strA004, "pop");
        builder.put("CHAT_HEAD_STORY_EVENT", "story_click");
        builder.put("CHAT_HEAD_SWIPE_UP_MINIMIZE_EVENT", "minimize");
        ImmutableMap immutableMapA16 = ECF.A16(builder, "CHAT_HEAD_SWITCH_EVENT", "uncollapse");
        C24750yX.A0C(immutableMapA16);
        this.A00 = immutableMapA16;
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder();
        builder2.put("CHAT_HEAD_ANIMATION_EARLY_RETURN", "animation_early_return");
        builder2.put("CHAT_HEAD_ANIMATION_CALLBACK_FAILED", "animation_failed");
        builder2.put("CHAT_HEAD_CLICK_BUBBLE_MINIMIZE_EVENT", "chat_head_click");
        builder2.put("CHAT_HEAD_CLICK_EMPTY_SPACE_MINIMIZE_EVENT", "empty_space_click");
        builder2.put("CHAT_HEAD_CLICK_HOME_BUTTON_MINIMIZE_EVENT", "home_button_click");
        builder2.put("CHAT_HEAD_DISMISS_EVENT", "dismiss");
        builder2.put("CHAT_HEAD_DROP_EVENT", "new_message_arrival");
        builder2.put("CHAT_HEAD_EXPAND_EVENT", "user_click");
        builder2.put("CHAT_HEAD_FLAKY_UI_EVENT", "flaky_ui");
        builder2.put(strA00, "inbox_long_press");
        builder2.put("CHAT_HEAD_NOTIFICATION_CLICK_EVENT", AbstractC93724aA.A00(1434));
        builder2.put("CHAT_HEAD_OPEN_FROM_INBOX_EVENT", "inbox_click");
        builder2.put(strA002, "multi_select_omnipicker_click");
        builder2.put(strA003, "omnipicker_click");
        builder2.put("CHAT_HEAD_OPEN_FROM_SEARCH_EVENT", "search_click");
        builder2.put("CHAT_HEAD_OPEN_IN_APP_EVENT", "chat_head_click");
        builder2.put(strA004, "message_arrival");
        builder2.put("CHAT_HEAD_STORY_EVENT", "story_click");
        builder2.put("CHAT_HEAD_SWIPE_UP_MINIMIZE_EVENT", AbstractC76793hO.A00(225));
        ImmutableMap immutableMapA162 = ECF.A16(builder2, "CHAT_HEAD_SWITCH_EVENT", "switch_bubble_click");
        C24750yX.A0C(immutableMapA162);
        this.A01 = immutableMapA162;
    }
}
