package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H1y, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35782H1y implements InterfaceC36431HSl, Serializable, Cloneable {
    public List customSettings;
    public String infoText;
    public Boolean smartSettingEnabled;
    public static final C58942lE A02 = ECF.A0z("smartSettingEnabled", (byte) 2, 1);
    public static final C58942lE A00 = ECF.A0z("customSettings", (byte) 15, 2);
    public static final C58942lE A01 = ECF.A0z("infoText", (byte) 11, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.smartSettingEnabled != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.smartSettingEnabled);
        }
        if (this.customSettings != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.customSettings);
            Iterator it = this.customSettings.iterator();
            while (it.hasNext()) {
                ((H27) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.infoText != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.infoText);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35782H1y) {
                    C35782H1y c35782H1y = (C35782H1y) obj;
                    Boolean bool = this.smartSettingEnabled;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = c35782H1y.smartSettingEnabled;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        List list = this.customSettings;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35782H1y.customSettings;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            String str = this.infoText;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = c35782H1y.infoText;
                            if (!GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A06(this.smartSettingEnabled, this.customSettings, this.infoText);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
