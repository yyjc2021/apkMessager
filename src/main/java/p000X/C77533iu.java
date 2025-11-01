package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.3iu */
/* loaded from: classes3.dex */
public final class C77533iu {
    public final List A00;
    public final /* synthetic */ C77523it A01;

    public C77533iu(C77523it c77523it) {
        this.A01 = c77523it;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        builder.add((Object) "free_messenger_open_camera_interstitial");
        builder.add((Object) "play_audio_interstitial");
        builder.add((Object) "url_interstitial");
        builder.add((Object) "upload_video_interstitial");
        builder.add((Object) "play_video_interstitial");
        builder.add((Object) "upload_audio_interstitial");
        builder.add((Object) "image_search_interstitial");
        builder.add((Object) "free_messenger_rtc_interstitial");
        builder.add((Object) "semi_free_messenger_open_camera_interstitial");
        builder.add((Object) "free_messenger_my_day_interstitial");
        builder.add((Object) "semi_free_messenger_send_gifs_interstitial");
        builder.add((Object) "free_messenger_send_video_interstitial");
        builder.add((Object) "semi_free_messenger_received_interstitial");
        builder.add((Object) "dialtone_toggle_interstitial");
        builder.add((Object) "dialtone_video_interstitial");
        builder.add((Object) "dialtone_photo_interstitial");
        builder.add((Object) "free_messenger_rooms_interstitial");
        builder.add((Object) "messenger_meta_ai_voice_interstitial");
        builder.add((Object) "messenger_ugc_ai_voice_interstitial");
        this.A00 = builder.build();
    }
}
