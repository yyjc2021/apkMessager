package p000X;

import com.facebook.p116ui.emoji.model.Emoji;

/* loaded from: classes6.dex */
public final class DMB implements E7X {
    public final /* synthetic */ C146096ru A00;
    public final /* synthetic */ C208559vc A01;
    public final /* synthetic */ C25185Brq A02;

    public DMB(C146096ru c146096ru, C208559vc c208559vc, C25185Brq c25185Brq) {
        this.A02 = c25185Brq;
        this.A00 = c146096ru;
        this.A01 = c208559vc;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r4
      0x0032: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:8:0x002a, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.E7X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C2l(CL1 cl1, Emoji emoji, String str, boolean z) {
        String str2;
        C24750yX.A0G(emoji, 0);
        C27596CyH c27596CyH = this.A02.A05;
        if (c27596CyH != null) {
            Emoji emoji2 = emoji;
            if (C24750yX.areEqual(emoji.A00(), "HOTLIKE")) {
                emoji2 = null;
            }
            c27596CyH.A00(emoji2, str);
            C146096ru c146096ru = this.A00;
            String strA00 = emoji.A00();
            BWS bwsA01 = c146096ru.A01(strA00);
            C208559vc c208559vc = this.A01;
            Integer num = C0RG.A0N;
            String str3 = null;
            if (bwsA01 != null) {
                str3 = bwsA01.instructionKeyName;
                str2 = bwsA01.templateName;
                if (str2 == null) {
                    str2 = "";
                }
            }
            c208559vc.A00(num, strA00, str3, str2, "");
        }
    }
}
