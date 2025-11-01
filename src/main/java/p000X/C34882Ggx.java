package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Ggx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34882Ggx implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.InterfaceC50832Of0
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C99824lL ACR() {
        C99824lL c99824lL = this.A00;
        if (c99824lL != null) {
            ECF.A1a("UnifiedStoriesCustomParticipantsRemoveResponse");
            return c99824lL;
        }
        C84803wu c84803wu = new C84803wu(C31111EhF.class, "UnifiedStoriesCustomParticipantsRemove", null, "input", "fbandroid", -2004130492, 384, 364162363L, 364162363L, false, true);
        c84803wu.A03(this.A01);
        C99824lL c99824lL2 = new C99824lL(c84803wu);
        this.A00 = c99824lL2;
        return c99824lL2;
    }
}
