package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.plugins.voiceclip.keyboard.VoiceClipComposerKeyboardFactoryImplementation;
import com.facebook.messaging.avatar.avatartab.plugins.keyboard.AvatarStickerLSKeyboardFactoryImplementation;
import com.facebook.messaging.composer.plugins.moredrawer.keyboard.MoreDrawerComposerKeyboardFactoryImplementation;
import com.facebook.messaging.emoji.plugins.expression.keyboard.EmojiComposerKeyboardFactoryImplementation;
import com.facebook.messaging.media.plugins.mediapicker.composerkeyboard.MediaPickerComposerKeyboardFactoryImplementation;
import com.facebook.messaging.nativepagereply.plugins.savedreplies.keyboard.BusinessInboxSavedRepliesComposerKeyboardImplementation;
import com.facebook.messaging.stickers.plugins.core.keyboardls.StickerLSKeyboardFactoryImplementation;

/* renamed from: X.6bY */
/* loaded from: classes4.dex */
public final class C137056bY {
    public VoiceClipComposerKeyboardFactoryImplementation A00;
    public AvatarStickerLSKeyboardFactoryImplementation A01;
    public MoreDrawerComposerKeyboardFactoryImplementation A02;
    public EmojiComposerKeyboardFactoryImplementation A03;
    public MediaPickerComposerKeyboardFactoryImplementation A04;
    public BusinessInboxSavedRepliesComposerKeyboardImplementation A05;
    public StickerLSKeyboardFactoryImplementation A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public final Context A0J;
    public final C0X0 A0K;
    public final LifecycleOwner A0L;
    public final FbUserSession A0M;
    public final AbstractC90674Kz A0O;
    public final C136706ay A0P;
    public final C137026bV A0Q;
    public final InterfaceC161447h8 A0R;
    public final InterfaceC161457h9 A0S;
    public final EBB A0T;
    public final InterfaceC165107nL A0V;
    public final C4H2 A0N = C1Y9.A02;
    public final C1YE A0U = C1YE.A01;

    public C137056bY(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C136706ay c136706ay, C137026bV c137026bV, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, EBB ebb, InterfaceC165107nL interfaceC165107nL) {
        this.A0J = context;
        this.A0O = abstractC90674Kz;
        this.A0V = interfaceC165107nL;
        this.A0T = ebb;
        this.A0R = interfaceC161447h8;
        this.A0S = interfaceC161457h9;
        this.A0P = c136706ay;
        this.A0Q = c137026bV;
        this.A0K = c0x0;
        this.A0L = lifecycleOwner;
        this.A0M = fbUserSession;
    }
}
