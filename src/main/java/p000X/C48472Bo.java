package p000X;

/* renamed from: X.2Bo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C48472Bo implements C4LJ {
    public static final String[] A00 = {"StoryDeepLinkLoadingActivity", "IntentUriHandler", "FacewebFragment"};

    @Override // p000X.C4LJ
    public /* bridge */ /* synthetic */ Integer AnA() {
        return 2;
    }

    @Override // p000X.C4LJ
    public void CGq(C48442Bl c48442Bl) {
        C24750yX.A0G(c48442Bl, 0);
        String[] strArr = A00;
        int i = 0;
        boolean z = false;
        do {
            if (AbstractC18140lj.A0c(c48442Bl.A04, strArr[i], false)) {
                z = true;
            }
            i++;
        } while (i < 3);
        if (z) {
            int i2 = 0;
            while (!AbstractC18140lj.A0c(c48442Bl.A02, strArr[i2], false) && (i2 = i2 + 1) < 3) {
            }
        }
    }
}
