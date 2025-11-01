package lid_odin_android;

import p000X.AbstractC29061Hl;
import p000X.BRY;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C46107LqW;
import p000X.CYC;

/* loaded from: classes6.dex */
public final class LidOdinAndroidBridge {
    public static final String predictLanguage(String str) {
        C24750yX.A0G(str, 0);
        C46107LqW c46107LqWA00 = ((CYC) AbstractC29061Hl.A06(C18P.A0K(), 83268)).A00(str);
        BRY bry = (BRY) c46107LqWA00.A00;
        return (!c46107LqWA00.A02 || bry == null) ? "" : bry.A01.code;
    }
}
