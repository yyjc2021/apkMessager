package com.facebook.messaging.montage.viewer.animation;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.p116ui.emoji.model.Emoji;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC143086mX;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC54061QnR;
import p000X.C120335lm;
import p000X.C18960nH;
import p000X.C22549AnT;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2IP;
import p000X.C5MC;
import p000X.DH5;
import p000X.InterfaceC77103i2;

/* loaded from: classes6.dex */
public final class MontageViewerReactionsComposerEmojiView extends ImageView {
    public C5MC A00;
    public final C273418w A01;
    public final InterfaceC77103i2 A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsComposerEmojiView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public static final void A00(Uri uri, MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView, Emoji emoji) throws Resources.NotFoundException {
        String path = uri.getPath();
        if (path != null) {
            try {
                AbstractC54061QnR.A04(new BufferedInputStream(new FileInputStream(path)), path).A03(new DH5(montageViewerReactionsComposerEmojiView, 0));
                return;
            } catch (FileNotFoundException e) {
                C18960nH.A0H("MontageViewerReactionsComposerEmojiView", "Failed to load lottie file", e);
            }
        }
        montageViewerReactionsComposerEmojiView.setImageDrawable(montageViewerReactionsComposerEmojiView.A02.AbQ(emoji));
        int dimensionPixelSize = montageViewerReactionsComposerEmojiView.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002f);
        montageViewerReactionsComposerEmojiView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        montageViewerReactionsComposerEmojiView.setClickable(true);
    }

    public final void A01(String str, boolean z) throws Resources.NotFoundException {
        Uri uriA01;
        C2IP c2ip = (C2IP) this.A02;
        BasicEmoji basicEmojiA03 = C2IP.A03(c2ip, str);
        if (basicEmojiA03 == null) {
            setImageDrawable(null);
            return;
        }
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(getContext());
        if (!z || (uriA01 = ((C120335lm) C273418w.A0D(this.A01)).A01(basicEmojiA03.A00(), new C22549AnT(31, basicEmojiA03, fbUserSessionA0G, this))) == null) {
            setImageDrawable(c2ip.Alb(basicEmojiA03, AbstractC143086mX.A00));
            int dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002f);
            setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            setClickable(true);
        } else {
            A00(uriA01, this, basicEmojiA03);
        }
        setContentDescription(basicEmojiA03.A00());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsComposerEmojiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsComposerEmojiView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = AbstractC165627oS.A0x();
        this.A01 = C273518x.A00(82586);
    }

    public /* synthetic */ MontageViewerReactionsComposerEmojiView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
