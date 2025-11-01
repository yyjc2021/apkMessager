package p000X;

import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7ZY */
/* loaded from: classes4.dex */
public final class C7ZY {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final boolean A01 = C18N.A1X((C4A5) C273418w.A0D(C273518x.A00(131089)), 72340744051889989L);

    public final void A00(ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource, ThreadKey threadKey, String str, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1853));
        if (c62112rgA0A.isSampled()) {
            String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
            c62112rgA0A.A7f("creation_session_id", str);
            C62112rg.A07(c62112rgA0A, "major_entry_point", C7U8.A00(composerInitParamsSpec$ComposerLaunchSource));
            c62112rgA0A.A0H("minor_entry_point");
            c62112rgA0A.A5N("is_chathead", Boolean.valueOf(z));
            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A);
            c62112rgA0A.A7f("thread_id", strA0g);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource, ThreadKey threadKey, String str, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(501));
        if (c62112rgA0A.isSampled()) {
            String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
            c62112rgA0A.A7f("creation_session_id", str);
            C62112rg.A07(c62112rgA0A, "major_entry_point", C7U8.A00(composerInitParamsSpec$ComposerLaunchSource));
            c62112rgA0A.A0H("minor_entry_point");
            c62112rgA0A.A5N("is_chathead", Boolean.valueOf(z));
            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A);
            c62112rgA0A.A7f("thread_id", strA0g);
            c62112rgA0A.Beo();
        }
    }
}
