package p000X;

import android.os.Bundle;
import com.facebook.messaging.media.viewer.communityhighlights.model.CommunityHighlightsMediaViewerArgs;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.sharedalbum.model.SharedAlbumMediaViewerArgs;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import java.util.ArrayList;

/* renamed from: X.7ZS */
/* loaded from: classes4.dex */
public final class C7ZS {
    public final MediaViewFragment A00(CommunityHighlightsMediaViewerArgs communityHighlightsMediaViewerArgs, SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs, MediaViewerTheme mediaViewerTheme, ThreadKey threadKey, MediaMessageItem mediaMessageItem, Integer num, String str, ArrayList arrayList, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        C24750yX.A0G(mediaMessageItem, 0);
        C24750yX.A0H(arrayList, 1, num);
        int i2 = -16777216;
        int i3 = -1;
        if (num != C0RG.A0j) {
            i2 = -1;
            i3 = -16777216;
        }
        if (mediaViewerTheme == null) {
            mediaViewerTheme = new MediaViewerTheme(null, i3, i3, i2);
            z5 = true;
        } else {
            z5 = false;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("media_message_item", mediaMessageItem);
        bundleA0G.putString("media_viewer_entry_point", C7U9.A00(num));
        bundleA0G.putBoolean("show_only_initial", true);
        bundleA0G.putParcelable("thread_key", threadKey);
        bundleA0G.putBoolean("should_hide_edit_button", z);
        bundleA0G.putBoolean("should_hide_add_to_story_top_bar_button", true);
        bundleA0G.putBoolean("should_hide_forward_button", z2);
        bundleA0G.putInt("video_starting_position_ms", i);
        bundleA0G.putBoolean("should_make_media_viewer_read_only", z3);
        bundleA0G.putBoolean("should_block_screenshots", false);
        bundleA0G.putParcelable("MEDIA_VIEWER_THEME", mediaViewerTheme);
        bundleA0G.putBoolean("DISABLE_GIF_AUTO_PLAY", false);
        bundleA0G.putBoolean("using_fallback_theme", z5);
        bundleA0G.putBoolean("is_view_once_message", false);
        bundleA0G.putParcelableArrayList("multi_media_message_item", arrayList);
        bundleA0G.putBoolean("disable_orientation_lock_args", z4);
        bundleA0G.putString("fb_group_post_url", str);
        bundleA0G.putParcelable("community_highlights_args", communityHighlightsMediaViewerArgs);
        bundleA0G.putParcelable("media_viewer_shared_album", sharedAlbumMediaViewerArgs);
        MediaViewFragment mediaViewFragment = new MediaViewFragment();
        mediaViewFragment.A0u = true;
        mediaViewFragment.setArguments(bundleA0G);
        return mediaViewFragment;
    }

    public final MediaViewFragment A01(MediaViewerTheme mediaViewerTheme, ThreadKey threadKey, MediaMessageItem mediaMessageItem, Integer num, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        boolean z10;
        boolean zA0V = C24750yX.A0V(mediaMessageItem, num);
        if (mediaViewerTheme == null) {
            mediaViewerTheme = new MediaViewerTheme(null, -16777216, -16777216, -1);
            z10 = true;
        } else {
            z10 = false;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("media_message_item", mediaMessageItem);
        bundleA0G.putString("media_viewer_entry_point", C7U9.A00(num));
        bundleA0G.putBoolean("show_only_initial", z);
        bundleA0G.putParcelable("thread_key", threadKey);
        bundleA0G.putBoolean("should_hide_edit_button", z2);
        bundleA0G.putBoolean("should_hide_add_to_story_top_bar_button", z3);
        bundleA0G.putBoolean("should_hide_forward_button", z4);
        bundleA0G.putInt("video_starting_position_ms", i);
        bundleA0G.putBoolean("should_make_media_viewer_read_only", z5);
        bundleA0G.putBoolean("should_block_screenshots", z6);
        bundleA0G.putParcelable("MEDIA_VIEWER_THEME", mediaViewerTheme);
        bundleA0G.putBoolean("DISABLE_GIF_AUTO_PLAY", z9);
        bundleA0G.putBoolean("using_fallback_theme", z10);
        if (str != null) {
            bundleA0G.putString("MEDIA_VIEWER_TITLE", str);
        }
        bundleA0G.putBoolean("is_view_once_message", z7);
        bundleA0G.putBoolean("use_immersive_overlay_background_args", z8);
        MediaViewFragment mediaViewFragment = new MediaViewFragment();
        mediaViewFragment.A0u = zA0V;
        mediaViewFragment.setArguments(bundleA0G);
        return mediaViewFragment;
    }
}
