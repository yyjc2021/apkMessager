package p000X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;
import com.facebook.messaging.keyboard.PermissionRequestKeyboardView;
import com.facebook.messaging.media.editing.photo.image.MultimediaEditorDraweeView;
import com.facebook.messaging.media.editing.photo.image.MultimediaEditorPhotoImageViewer;
import com.facebook.messaging.permissions.PermissionRequestIconView;
import com.facebook.orca.R;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultsView;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.common.VideoPlugin;
import com.facebook.widget.text.BetterTextView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KHW implements InterfaceC76003eL {

    /* renamed from: $t */
    public final int f2424$t;
    public final Object A00;

    public KHW(Object obj, int i) {
        this.f2424$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00db, code lost:
    
        if (r6 == null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC76003eL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void C98(View view) {
        PermissionRequestIconView permissionRequestIconView;
        View.OnClickListener onClickListenerA00;
        String str;
        PermissionRequestIconView permissionRequestIconView2;
        int iIntValue;
        String string;
        BetterTextView betterTextView;
        switch (this.f2424$t) {
            case 0:
                PermissionRequestKeyboardView permissionRequestKeyboardView = (PermissionRequestKeyboardView) view;
                C24750yX.A0G(permissionRequestKeyboardView, 0);
                VoiceClipKeyboardView voiceClipKeyboardView = (VoiceClipKeyboardView) this.A00;
                Context context = voiceClipKeyboardView.getContext();
                if (voiceClipKeyboardView.A0A == null) {
                    str = "permissionRequestTextProvider";
                } else {
                    String strA0t = C18N.A0t(context, 2132018773);
                    PermissionRequestIconView permissionRequestIconView3 = permissionRequestKeyboardView.A00;
                    if (permissionRequestIconView3 != null) {
                        BetterTextView betterTextView2 = permissionRequestIconView3.A02;
                        if (betterTextView2 != null) {
                            betterTextView2.setText(strA0t);
                        }
                        onClickListenerA00 = new TXt(voiceClipKeyboardView, 1);
                        permissionRequestIconView = permissionRequestKeyboardView.A00;
                        break;
                    }
                    str = "permissionRequestIconView";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                RichVideoPlayer richVideoPlayer = (RichVideoPlayer) view;
                C42549KBv c42549KBv = (C42549KBv) this.A00;
                C39162Ihj c39162Ihj = new C39162Ihj(richVideoPlayer.getContext(), null, 0);
                FrameLayout frameLayout = ((VideoPlugin) c39162Ihj).A03;
                C24750yX.A0G(frameLayout, 1);
                J8P j8p = new J8P();
                j8p.A00 = frameLayout;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39162Ihj.A00 = j8p;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42549KBv.A02 = c39162Ihj;
                richVideoPlayer.A0R(c39162Ihj);
                View.OnLayoutChangeListener onLayoutChangeListener = c42549KBv.A00;
                if (onLayoutChangeListener != null) {
                    ((VideoPlugin) c42549KBv.A02).A03.addOnLayoutChangeListener(onLayoutChangeListener);
                    return;
                }
                return;
            case 2:
                ImageView imageView = (ImageView) view;
                C24750yX.A0G(imageView, 0);
                MultimediaEditorPhotoImageViewer multimediaEditorPhotoImageViewer = (MultimediaEditorPhotoImageViewer) this.A00;
                CallerContext callerContext = MultimediaEditorPhotoImageViewer.A0C;
                View.OnLayoutChangeListener onLayoutChangeListener2 = multimediaEditorPhotoImageViewer.A01;
                if (onLayoutChangeListener2 != null) {
                    imageView.addOnLayoutChangeListener(onLayoutChangeListener2);
                }
                if (imageView instanceof MultimediaEditorDraweeView) {
                    C40623JLr c40623JLr = new C40623JLr(multimediaEditorPhotoImageViewer);
                    multimediaEditorPhotoImageViewer.A04 = c40623JLr;
                    MultimediaEditorDraweeView multimediaEditorDraweeView = (MultimediaEditorDraweeView) imageView;
                    multimediaEditorDraweeView.A02 = c40623JLr;
                    multimediaEditorDraweeView.A03 = multimediaEditorPhotoImageViewer.A09;
                }
                J8P j8p2 = new J8P();
                j8p2.A00 = imageView;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                multimediaEditorPhotoImageViewer.A03 = j8p2;
                return;
            case 3:
                C24750yX.A0G(view, 0);
                view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC42268K0z(view, this.A00, 2));
                return;
            case 4:
                permissionRequestIconView2 = (PermissionRequestIconView) view;
                C41999JtV c41999JtV = (C41999JtV) this.A00;
                Integer num = c41999JtV.A0O.A04;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    c41999JtV.A0H.get();
                    iIntValue = 2132025440;
                }
                string = permissionRequestIconView2.getContext().getString(iIntValue);
                betterTextView = permissionRequestIconView2.A02;
                if (betterTextView == null) {
                    betterTextView.setText(string);
                    return;
                }
                return;
            case 5:
                permissionRequestIconView2 = (PermissionRequestIconView) view.requireViewById(R.id._name_removed__res_0x7f0b15a3);
                Context context2 = view.getContext();
                ((C41999JtV) this.A00).A0H.get();
                string = context2.getString(2132025440);
                betterTextView = permissionRequestIconView2.A02;
                if (betterTextView == null) {
                }
                break;
            case 6:
                C24750yX.A0G(view, 0);
                view.setRotation(-((C41694Jlv) this.A00).A00);
                return;
            case 7:
                permissionRequestIconView = (PermissionRequestIconView) view;
                C24750yX.A0G(permissionRequestIconView, 0);
                C39193IiO c39193IiO = (C39193IiO) this.A00;
                String str2 = c39193IiO.A0J;
                BetterTextView betterTextView3 = permissionRequestIconView.A02;
                if (betterTextView3 != null) {
                    betterTextView3.setText(str2);
                }
                onClickListenerA00 = K09.A00(c39193IiO, 105);
                BetterTextView betterTextView4 = permissionRequestIconView.A01;
                if (betterTextView4 != null) {
                    betterTextView4.setOnClickListener(onClickListenerA00);
                    return;
                }
                return;
            default:
                ContentSearchResultsView contentSearchResultsView = (ContentSearchResultsView) view;
                contentSearchResultsView.A03 = new JOZ(this);
                contentSearchResultsView.A04 = new C40683JOa(this);
                contentSearchResultsView.A05 = new C41595JkB(this, contentSearchResultsView);
                contentSearchResultsView.A0C = false;
                contentSearchResultsView.A06 = new C40684JOb(this);
                return;
        }
    }
}
