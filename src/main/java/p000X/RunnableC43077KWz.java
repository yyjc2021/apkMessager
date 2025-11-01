package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.KWz */
/* loaded from: classes8.dex */
public final class RunnableC43077KWz implements Runnable {
    public static final String __redex_internal_original_name = "GeneratedStickerSearchFragment$maybeGenerateStickers$1";
    public final /* synthetic */ GeneratedStickerSearchFragment A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;

    public RunnableC43077KWz(GeneratedStickerSearchFragment generatedStickerSearchFragment, String str, boolean z) {
        this.A00 = generatedStickerSearchFragment;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        ImmutableList immutableList;
        GeneratedStickerSearchFragment generatedStickerSearchFragment = this.A00;
        String str2 = this.A01;
        boolean z = this.A02;
        AbstractC93754aD.A17(generatedStickerSearchFragment.A08);
        InterfaceC78153k7 interfaceC78153k7 = generatedStickerSearchFragment.A03;
        if (interfaceC78153k7 != null) {
            interfaceC78153k7.Bki(C0RG.A01);
        }
        AbstractC36438HSt.A1A(generatedStickerSearchFragment.A0B);
        FbImageButton fbImageButton = generatedStickerSearchFragment.A07;
        if (fbImageButton != null) {
            fbImageButton.setEnabled(false);
            AbstractC36436HSr.A1H(fbImageButton, EnumC34131dQ.A2a, AbstractC165617oR.A0D(generatedStickerSearchFragment.A0V), AbstractC165627oS.A0o(generatedStickerSearchFragment.A0P).Ak6());
        }
        StickerGridView stickerGridView = generatedStickerSearchFragment.A0B;
        if (stickerGridView != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C24750yX.A0F(builder);
            Integer num = C0RG.A0C;
            builder.add((Object) new C40884JWn(null, num));
            builder.add((Object) new C40884JWn(null, num));
            builder.add((Object) new C40884JWn(null, num));
            builder.add((Object) new C40884JWn(null, num));
            if (z && (immutableList = generatedStickerSearchFragment.A0F) != null) {
                builder.addAll(immutableList);
            }
            stickerGridView.A0e(null, C1C4.A01(builder), null, str2, true);
            C273418w.A07(generatedStickerSearchFragment.A0O).A08(new KT1(stickerGridView), 100L);
            GeneratedStickerSearchFragment.A0D(generatedStickerSearchFragment, C0RG.A01);
        }
        C71T c71t = (C71T) C273418w.A0D(generatedStickerSearchFragment.A0S);
        FbUserSession fbUserSession = generatedStickerSearchFragment.A01;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            String str3 = generatedStickerSearchFragment.A0K;
            if (str3 == null) {
                str = "promptSessionId";
            } else {
                String str4 = generatedStickerSearchFragment.A0L;
                if (str4 != null) {
                    SettableFuture settableFutureA04 = c71t.A04(fbUserSession, null, null, str2, str3, str4, z);
                    generatedStickerSearchFragment.A0H = settableFutureA04;
                    C37816Hxy c37816Hxy = generatedStickerSearchFragment.A0A;
                    if (c37816Hxy == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C273418w.A0J(generatedStickerSearchFragment.A0X, c37816Hxy, settableFutureA04);
                    return;
                }
                str = "threadSessionId";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
