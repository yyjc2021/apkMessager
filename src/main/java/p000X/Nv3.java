package p000X;

import com.android.billingclient.api.SkuDetails;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class Nv3 implements OYk {
    public C46987MZi A02() {
        if (this instanceof LxL) {
            return ((LxL) this).A00;
        }
        if (this instanceof LxK) {
            return null;
        }
        return ((LxJ) this).A00;
    }

    public SkuDetails A03() {
        if ((this instanceof LxL) || !(this instanceof LxK)) {
            return null;
        }
        return ((LxK) this).A00;
    }

    public /* synthetic */ boolean A04(String str) {
        if (this instanceof LxL) {
            return AnonymousClass001.A1O(str.length());
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        if (r0 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
    
        if (r0 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0051, code lost:
    
        return r0.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0052, code lost:
    
        return null;
     */
    @Override // p000X.OYk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ String AF2(String str) {
        MU9 mu9A01;
        Object next;
        String str2;
        if (!(this instanceof LxL)) {
            return null;
        }
        LxL lxL = (LxL) this;
        if (str == null || str.length() == 0) {
            mu9A01 = LxL.A01(lxL);
        } else {
            List list = lxL.A00.A06;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (C24750yX.areEqual(((MU9) next).A02, str)) {
                        break;
                    }
                }
                MU9 mu9 = (MU9) next;
                if (mu9 != null && (str2 = mu9.A03) != null && str2.length() != 0) {
                    lxL.A02 = str;
                    return str2;
                }
            }
            mu9A01 = LxL.A01(lxL);
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Class cls = this instanceof LxK ? LxK.class : this instanceof LxJ ? LxJ.class : this instanceof LxL ? LxL.class : getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        sbA0k.append(AbstractC069208n.A01(cls));
        sbA0k.append("(originalCatalogId='");
        sbA0k.append(B3d());
        sbA0k.append("', skuId='");
        sbA0k.append(BEN());
        sbA0k.append("', price='");
        sbA0k.append(B7H());
        sbA0k.append("', priceAmountMicros=");
        sbA0k.append(B7I());
        sbA0k.append(", priceCurrencyCode='");
        sbA0k.append(B7J());
        return AnonymousClass001.A0g(sbA0k, '\'');
    }
}
