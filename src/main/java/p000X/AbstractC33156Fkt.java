package p000X;

/* renamed from: X.Fkt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33156Fkt {
    public static final C2MG A00(int i) {
        for (C2MG c2mg : C2MG.A00) {
            if (c2mg.dbValue == i) {
                return c2mg;
            }
        }
        throw AbstractC10760Rg.A03("Unknown AdminType dbValue of ", i);
    }
}
