package p000X;

import com.facebook.messaging.neo.threadviewbannerentrypoint.KidThreadBannerNotificationsManager;
import com.google.common.base.Function;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rU */
/* loaded from: classes5.dex */
public final class C187268rU implements Function {

    /* renamed from: $t */
    public final int f484$t;
    public final Object A00;

    @NeverInline
    public C187268rU(Object obj, int i) {
        this.f484$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static C194689Gi A00(C9GC c9gc) {
        return (C194689Gi) ((C194699Gj) c9gc.A0T(C194699Gj.class, -186776911)).A0w().A0L(-2054301722, C194689Gi.class, -1114774483);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x017e  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        C207969ty c207969ty;
        Object obj2;
        String str;
        String strA0t;
        String strA0k;
        String strA0t2;
        String strA0t3;
        C194689Gi c194689GiA00;
        switch (this.f484$t) {
            case 0:
            case 1:
                return ((C44n) obj).A00();
            case 2:
            case 3:
            case 4:
            default:
                return ((Function1) this.A00).invoke(obj);
            case 5:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                ImmutableList immutableList = KidThreadBannerNotificationsManager.A0C;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
                    c207969ty = new C207969ty();
                } else {
                    C9GC c9gc = (C9GC) obj2;
                    if (((C194699Gj) c9gc.A0T(C194699Gj.class, -186776911)) != null && ((C194699Gj) c9gc.A0T(C194699Gj.class, -186776911)).A0w() != null && A00(c9gc) != null && A00(c9gc).A0w() != null && !Platform.stringIsNullOrEmpty(A00(c9gc).A0q()) && !Platform.stringIsNullOrEmpty(A00(c9gc).A0w().A0k()) && !Platform.stringIsNullOrEmpty(A00(c9gc).A0t(1583504483)) && !Platform.stringIsNullOrEmpty(A00(c9gc).A0t(-1618432855))) {
                        str = "";
                        if (((C194699Gj) c9gc.A0T(C194699Gj.class, -186776911)) == null || ((C194699Gj) c9gc.A0T(C194699Gj.class, -186776911)).A0w() == null || (c194689GiA00 = A00(c9gc)) == null) {
                            strA0t = "";
                            strA0k = "";
                            strA0t2 = "";
                            strA0t3 = "";
                        } else {
                            String strA0q = c194689GiA00.A0q() != null ? c194689GiA00.A0q() : "";
                            strA0k = (c194689GiA00.A0w() == null || c194689GiA00.A0w().A0k() == null) ? "" : c194689GiA00.A0w().A0k();
                            strA0t2 = c194689GiA00.A0t(-1618432855) != null ? c194689GiA00.A0t(-1618432855) : "";
                            strA0t3 = c194689GiA00.A0t(1583504483) != null ? c194689GiA00.A0t(1583504483) : "";
                            strA0t = c194689GiA00.A0t(-1684815471) != null ? c194689GiA00.A0t(-1684815471) : "";
                            str = strA0q;
                        }
                        c207969ty = new C207969ty();
                        c207969ty.A04 = str;
                        C2N6.A07(str, "bannerTitle");
                        c207969ty.A03 = strA0k;
                        C2N6.A07(strA0k, "bannerMessage");
                        c207969ty.A02 = strA0t2;
                        C2N6.A07(strA0t2, "bannerIdentifier");
                        c207969ty.A01 = strA0t3;
                        C2N6.A07(strA0t3, "actionLink");
                        if (!c207969ty.A05.contains("actionLink")) {
                            HashSet hashSetA0y = C18N.A0y(c207969ty.A05);
                            c207969ty.A05 = hashSetA0y;
                            hashSetA0y.add("actionLink");
                        }
                        c207969ty.A00 = strA0t;
                    }
                }
                C201699he c201699he = new C201699he();
                c201699he.A00 = c207969ty.A00;
                c201699he.A01 = c207969ty.A01;
                String str2 = c207969ty.A02;
                C2N6.A07(str2, "bannerIdentifier");
                c201699he.A02 = str2;
                String str3 = c207969ty.A03;
                C2N6.A07(str3, "bannerMessage");
                c201699he.A03 = str3;
                String str4 = c207969ty.A04;
                C2N6.A07(str4, "bannerTitle");
                c201699he.A04 = str4;
                c201699he.A05 = Collections.unmodifiableSet(c207969ty.A05);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c201699he;
            case 6:
                List list = (List) obj;
                BTL btl = (BTL) this.A00;
                if (list == null) {
                    throw AnonymousClass001.A0O();
                }
                String str5 = btl.A00;
                boolean z = btl.A01;
                C24750yX.A0G(str5, 1);
                return new BTL(str5, list, z);
        }
    }
}
