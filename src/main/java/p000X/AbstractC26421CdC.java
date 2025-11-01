package p000X;

/* renamed from: X.CdC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26421CdC {
    public static final CLM A00(Integer num) {
        for (CLM clm : CLM.values()) {
            int i = clm.value;
            if (num != null && i == num.intValue()) {
                return clm;
            }
        }
        return null;
    }
}
