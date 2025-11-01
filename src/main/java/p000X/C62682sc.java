package p000X;

import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.user.model.UserKey;
import com.google.common.base.Function;
import java.util.Collection;

/* renamed from: X.2sc */
/* loaded from: classes2.dex */
public final class C62682sc implements Function {

    /* renamed from: $t */
    public final int f188$t;

    public C62682sc(int i) {
        this.f188$t = i;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        switch (this.f188$t) {
            case 0:
                C275219w c275219w = (C275219w) obj;
                return AbstractC10760Rg.A0k(c275219w.A00, " ", c275219w.A01);
            case 1:
                return ((C275219w) obj).A00;
            case 2:
                return ((DataFetchDisposition) obj).A02;
            case 3:
                return ((DataFetchDisposition) obj).A04;
            case 4:
                return ((DataFetchDisposition) obj).A03;
            case 5:
                return ((DataFetchDisposition) obj).A01;
            case 6:
                return ((DataFetchDisposition) obj).A05;
            case 7:
                return ((DataFetchDisposition) obj).A06;
            case 8:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null) {
                    Collection collectionA00 = abstractC1519679d.A00();
                    if (!collectionA00.isEmpty()) {
                        return collectionA00.iterator().next();
                    }
                }
                return null;
            case 9:
                return Integer.valueOf(((EnumC36231hP) obj).dbValue);
            case 10:
                return new UserKey(EnumC27841Bf.FACEBOOK, (String) obj);
            default:
                return null;
        }
    }
}
