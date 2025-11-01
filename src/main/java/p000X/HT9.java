package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.common.util.TriState;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.smartcapture.logging.C0251MC;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HT9 implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f2103$t;
    public final Object A00;

    @NeverInline
    public HT9(Object obj, int i) {
        this.f2103$t = i;
        this.A00 = obj;
    }

    public static C39458IpM A00(EnumC56818SXa enumC56818SXa, String str, String str2, List list) {
        return new C39458IpM(enumC56818SXa, str, str2, list.size());
    }

    public static Object A01(Object obj, Object obj2) {
        Object value;
        Object value2;
        boolean zA1U = AnonymousClass001.A1U(obj);
        C37451Hqs c37451Hqs = (C37451Hqs) ((HT9) obj2).A00;
        C0WC c0wc = c37451Hqs.A0C;
        if (zA1U) {
            do {
                value2 = c0wc.getValue();
            } while (!c0wc.AH4(value2, C41784JnU.A01(null, null, (C41784JnU) value2, null, null, C18N.A0t(c37451Hqs.A00, 2132026484), null, 0.0f, 1834495, false, false, false, false, false, false)));
        } else {
            do {
                value = c0wc.getValue();
            } while (!c0wc.AH4(value, C41784JnU.A01(null, null, (C41784JnU) value, null, null, C18N.A0t(c37451Hqs.A00, 2132026485), null, 0.0f, 1834495, false, false, false, false, true, false)));
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x003a A[EDGE_INSN: B:72:0x003a->B:55:0x003a BREAK  A[LOOP:0: B:58:0x0041->B:74:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(Object obj, Object obj2) {
        Iterator it;
        List list = (List) obj;
        C39562Ir3 c39562Ir3 = (C39562Ir3) ((HT9) obj2).A00;
        C40961JZq c40961JZq = c39562Ir3.A09;
        if (c40961JZq == null) {
            C24750yX.A0O("navigationManager");
            throw C0RU.createAndThrow();
        }
        if (c40961JZq.A00 instanceof C42829KNa) {
            C24750yX.A0G(list, 0);
            c40961JZq.A02(new C42829KNa(list));
            boolean z = list instanceof Collection;
            if (!z || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (it2.next() instanceof KNA) {
                        break;
                    }
                }
                if (z || !list.isEmpty()) {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (it.next() instanceof KNC) {
                            C0WC c0wc = c39562Ir3.A0L;
                            while (!c0wc.AH4(c0wc.getValue(), EnumC39835Ivg.A06)) {
                            }
                        }
                    }
                }
            } else if (z) {
                it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                    }
                }
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x003a A[EDGE_INSN: B:72:0x003a->B:55:0x003a BREAK  A[LOOP:0: B:58:0x0041->B:74:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(Object obj, Object obj2) {
        Iterator it;
        List list = (List) obj;
        C39563Ir4 c39563Ir4 = (C39563Ir4) ((HT9) obj2).A00;
        C40961JZq c40961JZq = c39563Ir4.A09;
        if (c40961JZq == null) {
            C24750yX.A0O("navigationManager");
            throw C0RU.createAndThrow();
        }
        if (c40961JZq.A00 instanceof C42829KNa) {
            C24750yX.A0G(list, 0);
            c40961JZq.A02(new C42829KNa(list));
            boolean z = list instanceof Collection;
            if (!z || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (it2.next() instanceof KNA) {
                        break;
                    }
                }
                if (z || !list.isEmpty()) {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (it.next() instanceof KNC) {
                            C0WC c0wc = c39563Ir4.A0K;
                            while (!c0wc.AH4(c0wc.getValue(), EnumC39835Ivg.A06)) {
                            }
                        }
                    }
                }
            } else if (z) {
                it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                    }
                }
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0089 A[PHI: r10
      0x0089: PHI (r10v4 boolean) = (r10v1 boolean), (r10v5 boolean) binds: [B:181:0x0087, B:179:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0098 A[PHI: r10
      0x0098: PHI (r10v2 boolean) = (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:181:0x0087, B:183:0x0091, B:185:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A04(Object obj, Object obj2) {
        Object value;
        C40960JZp c40960JZp;
        boolean z;
        boolean z2;
        boolean z3;
        C43753Kkb c43753KkbA00;
        String str;
        boolean z4;
        C41741Jmm c41741Jmm;
        Object next;
        ImagineError.Unknown unknown;
        C41754Jmz c41754Jmz;
        int i;
        List listA0u;
        JZE jze = (JZE) obj;
        C37457Hr2 c37457Hr2 = (C37457Hr2) ((HT9) obj2).A00;
        boolean z5 = false;
        if (jze != null && (listA0u = AbstractC12100Xa.A0u(jze.A02, c37457Hr2.A07.A00)) != null && (!(listA0u instanceof Collection) || !listA0u.isEmpty())) {
            Iterator it = listA0u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ImagineGeneratedMedia imagineGeneratedMedia = ((C41754Jmz) it.next()).A01;
                if (imagineGeneratedMedia != null && imagineGeneratedMedia.A01.A00()) {
                    z5 = true;
                    break;
                }
            }
        }
        c37457Hr2.A02.A0E(C37457Hr2.A00(c37457Hr2, jze != null ? jze.A01 : "user_generated"), z5);
        C0WC c0wc = c37457Hr2.A0E;
        do {
            value = c0wc.getValue();
            c40960JZp = (C40960JZp) value;
        } while (!c0wc.AH4(value, new C40960JZp(c40960JZp.A01, c40960JZp.A03, c40960JZp.A02, jze != null ? jze.A02 : C17700kr.A00, c40960JZp.A00, c40960JZp.A06, c40960JZp.A09, c40960JZp.A08, c40960JZp.A05, c40960JZp.A0A)));
        if (jze != null) {
            List list = jze.A02;
            if ((list instanceof Collection) && list.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = list.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (((C41754Jmz) it2.next()).A02 == C0RG.A0C && (i = i + 1) < 0) {
                        AbstractC16250gj.A1K();
                        throw C0RU.createAndThrow();
                    }
                }
            }
            z = i == jze.A00;
        }
        ImagineError imagineError = (jze == null || (c41754Jmz = (C41754Jmz) AbstractC12100Xa.A0V(jze.A02)) == null) ? null : c41754Jmz.A00;
        if (z) {
            z2 = true;
            if (!(imagineError instanceof ImagineError.Unknown)) {
                z2 = false;
                if (z) {
                    if (AbstractC41824JoH.A02(c37457Hr2.A01, c37457Hr2.A07)) {
                        z3 = imagineError instanceof ImagineError.NoMEmuProfile;
                    }
                }
            }
        }
        if (!z2 || !(imagineError instanceof ImagineError.Unknown) || (unknown = (ImagineError.Unknown) imagineError) == null || !unknown.A01) {
            c43753KkbA00 = null;
            if (jze == null) {
                str = null;
            }
            z4 = false;
            c37457Hr2.A0G = z4;
            if (z3) {
                c37457Hr2.A0A.invoke(new C39529IqW(null, jze.A01, null, false));
            } else {
                if (z2) {
                    c41741Jmm = new C41741Jmm(((ImagineError.Unknown) imagineError).A00, c43753KkbA00);
                } else if (str != null) {
                    c41741Jmm = new C41741Jmm(str, null);
                } else if (z) {
                    c41741Jmm = new C41741Jmm(null, null);
                }
                c37457Hr2.A06.A01(c41741Jmm);
            }
            return C0Es.A00;
        }
        c43753KkbA00 = C43753Kkb.A00(c37457Hr2, jze, 45);
        List list2 = jze.A02;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            ImagineGeneratedMedia imagineGeneratedMedia2 = ((C41754Jmz) it3.next()).A01;
            arrayListA1R.add(imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A0H : null);
        }
        Iterator it4 = arrayListA1R.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            String str2 = (String) next;
            if (str2 != null && !AbstractC18130li.A0Q(str2)) {
                break;
            }
        }
        str = (String) next;
        if (str == null || AbstractC18130li.A0Q(str)) {
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    if (((C41754Jmz) it5.next()).A00 != null) {
                    }
                }
            }
            z4 = false;
            c37457Hr2.A0G = z4;
            if (z3) {
            }
            return C0Es.A00;
        }
        z4 = true;
        c37457Hr2.A0G = z4;
        if (z3) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0081 A[PHI: r10
      0x0081: PHI (r10v6 boolean) = (r10v3 boolean), (r10v7 boolean) binds: [B:132:0x007f, B:130:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0090 A[PHI: r10
      0x0090: PHI (r10v4 boolean) = (r10v3 boolean), (r10v6 boolean), (r10v6 boolean) binds: [B:132:0x007f, B:134:0x0089, B:136:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A05(Object obj, Object obj2) {
        Object value;
        C40337JAg c40337JAg;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object next;
        C41741Jmm c41741Jmm;
        ImagineError.Unknown unknown;
        C37447Hqo c37447Hqo = (C37447Hqo) ((HT9) obj2).A00;
        List list = ((J9P) obj).A01;
        List listA0u = AbstractC12100Xa.A0u(list, c37447Hqo.A07.A00);
        boolean z5 = false;
        if (!(listA0u instanceof Collection) || !listA0u.isEmpty()) {
            Iterator it = listA0u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ImagineGeneratedMedia imagineGeneratedMedia = ((C41754Jmz) it.next()).A01;
                if (imagineGeneratedMedia != null && imagineGeneratedMedia.A01.A00()) {
                    z5 = true;
                    break;
                }
            }
        }
        c37447Hqo.A02.A0E("suggested", z5);
        C0WC c0wc = c37447Hqo.A0J;
        do {
            value = c0wc.getValue();
            C40337JAg c40337JAg2 = (C40337JAg) value;
            String str = c40337JAg2.A03;
            String str2 = c40337JAg2.A02;
            ImageAspectRatio imageAspectRatio = c40337JAg2.A00;
            String str3 = c40337JAg2.A01;
            boolean z6 = c40337JAg2.A05;
            boolean z7 = c40337JAg2.A06;
            C24750yX.A0G(str, 0);
            AbstractC22363AkO.A1U(str2, list, imageAspectRatio, str3);
            c40337JAg = new C40337JAg();
            c40337JAg.A03 = str;
            c40337JAg.A02 = str2;
            c40337JAg.A04 = list;
            c40337JAg.A00 = imageAspectRatio;
            c40337JAg.A01 = str3;
            c40337JAg.A05 = z6;
            c40337JAg.A06 = z7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, c40337JAg));
        if (list.isEmpty()) {
            z = false;
            break;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((C41754Jmz) it2.next()).A02 != C0RG.A0C) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        C41754Jmz c41754Jmz = (C41754Jmz) AbstractC12100Xa.A0V(list);
        ImagineError imagineError = c41754Jmz != null ? c41754Jmz.A00 : null;
        if (z) {
            z2 = true;
            if (!(imagineError instanceof ImagineError.Unknown)) {
                z2 = false;
                if (z) {
                    if (AbstractC41824JoH.A02(c37447Hqo.A01, c37447Hqo.A07)) {
                        z3 = imagineError instanceof ImagineError.NoMEmuProfile;
                    }
                }
            }
        }
        if (z2 && (imagineError instanceof ImagineError.Unknown) && (unknown = (ImagineError.Unknown) imagineError) != null) {
            boolean z8 = unknown.A01;
            z4 = true;
            if (!z8) {
            }
        } else {
            z4 = false;
        }
        C43758Kkg c43758KkgA01 = C43758Kkg.A01(c37447Hqo, 0);
        if (!z4) {
            c43758KkgA01 = null;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            ImagineGeneratedMedia imagineGeneratedMedia2 = ((C41754Jmz) it3.next()).A01;
            arrayListA1R.add(imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A0H : null);
        }
        Iterator it4 = arrayListA1R.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            String str4 = (String) next;
            if (str4 != null && !AbstractC18130li.A0Q(str4)) {
                break;
            }
        }
        String str5 = (String) next;
        if (z3) {
            SpotlightItem spotlightItem = c37447Hqo.A08;
            if (spotlightItem == null) {
                C24750yX.A0O("spotlightItem");
                throw C0RU.createAndThrow();
            }
            int iA05 = AnonymousClass001.A05(list);
            C39526IqT c39526IqT = new C39526IqT();
            c39526IqT.A02 = spotlightItem;
            c39526IqT.A00 = 0;
            c39526IqT.A01 = iA05;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37447Hqo.A0D.invoke(c39526IqT);
        } else {
            if (z2) {
                c41741Jmm = new C41741Jmm(((ImagineError.Unknown) imagineError).A00, c43758KkgA01);
            } else if (str5 != null) {
                c41741Jmm = new C41741Jmm(str5, null);
            } else if (z) {
                c41741Jmm = new C41741Jmm(null, null);
            }
            c37447Hqo.A06.A01(c41741Jmm);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x005d A[PHI: r12
      0x005d: PHI (r12v4 boolean) = (r12v0 boolean), (r12v5 boolean) binds: [B:129:0x005b, B:127:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0091 A[PHI: r12
      0x0091: PHI (r12v1 boolean) = (r12v0 boolean), (r12v4 boolean) binds: [B:129:0x005b, B:131:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00bc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A06(Object obj, Object obj2) {
        String str;
        Integer num;
        int i;
        boolean z;
        boolean z2;
        C22816AsA c22816AsA;
        Iterator it;
        Object next;
        C41741Jmm c41741Jmm;
        C41754Jmz c41754Jmz;
        ImagineGeneratedMedia imagineGeneratedMedia;
        String str2;
        C41754Jmz c41754Jmz2;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        JZE jze = (JZE) obj;
        C37455Hqz c37455Hqz = (C37455Hqz) ((HT9) obj2).A00;
        AbstractC40253J6q abstractC40253J6q = c37455Hqz.A0B;
        if (abstractC40253J6q instanceof C39509IqC) {
            boolean zA1W = C18O.A1W((jze == null || (c41754Jmz2 = (C41754Jmz) AbstractC12100Xa.A0V(jze.A02)) == null || (imagineGeneratedMedia2 = c41754Jmz2.A01) == null) ? null : imagineGeneratedMedia2.A01, EnumC40013Iyc.A04);
            c37455Hqz.A05.A0E(c37455Hqz.A0K, zA1W);
            if (jze != null) {
                str = jze.A01;
                List list = jze.A02;
                if ((list instanceof Collection) && list.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it2 = list.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        if (((C41754Jmz) it2.next()).A02 == C0RG.A0C && (i = i + 1) < 0) {
                            AbstractC16250gj.A1K();
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                boolean zA1P = AnonymousClass001.A1P(i, jze.A00);
                C41754Jmz c41754Jmz3 = (C41754Jmz) AbstractC12100Xa.A0V(list);
                ImagineError imagineError = c41754Jmz3 != null ? c41754Jmz3.A00 : null;
                if (zA1P && c37455Hqz.A0g) {
                    z = true;
                    if (!(imagineError instanceof ImagineError.NoMEmuProfile)) {
                    }
                } else {
                    z = false;
                    if (zA1P) {
                        if (imagineError instanceof ImagineError.Unknown) {
                            z2 = true;
                            ImagineError.Unknown unknown = (ImagineError.Unknown) imagineError;
                            if (unknown != null && unknown.A01) {
                                c22816AsA = new C22816AsA(c37455Hqz, str, 2, zA1W);
                            }
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = it.next();
                                    ImagineGeneratedMedia imagineGeneratedMedia3 = ((C41754Jmz) next).A01;
                                    if (imagineGeneratedMedia3 != null && (str2 = imagineGeneratedMedia3.A0H) != null && !AbstractC18130li.A0Q(str2)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C41754Jmz c41754Jmz4 = (C41754Jmz) next;
                            String str3 = (c41754Jmz4 != null || (imagineGeneratedMedia = c41754Jmz4.A01) == null) ? null : imagineGeneratedMedia.A0H;
                            if (z) {
                                if (z2) {
                                    c41741Jmm = new C41741Jmm(((ImagineError.Unknown) imagineError).A00, c22816AsA);
                                } else if (zA1P) {
                                    c41741Jmm = new C41741Jmm(null, c22816AsA);
                                } else if (str3 != null) {
                                    c41741Jmm = new C41741Jmm(str3, null);
                                }
                                c37455Hqz.A0A.A01(c41741Jmm);
                            } else {
                                C37455Hqz.A06(c37455Hqz, new C39529IqW(null, str, null, false));
                            }
                            c41754Jmz = (C41754Jmz) AbstractC12100Xa.A0V(list);
                            if (c41754Jmz == null) {
                                num = c41754Jmz.A02;
                            }
                            boolean z3 = false;
                            if (num == C0RG.A01) {
                                z3 = true;
                                C37455Hqz.A0B(c37455Hqz, str, null, false, ((C41770JnF) c37455Hqz.A0W.getValue()).A03);
                            }
                            C39509IqC c39509IqC = (C39509IqC) abstractC40253J6q;
                            C37455Hqz.A04(c37455Hqz, new C39509IqC(jze != null ? new JZE(jze.A01, jze.A02, jze.A00, AbstractC22359AkK.A1a(c37455Hqz.A0Y)) : null, c39509IqC.A01, z3, c39509IqC.A02), false);
                        } else {
                            z2 = false;
                        }
                        c22816AsA = null;
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                            }
                        }
                        C41754Jmz c41754Jmz42 = (C41754Jmz) next;
                        if (c41754Jmz42 != null) {
                            if (z) {
                            }
                            c41754Jmz = (C41754Jmz) AbstractC12100Xa.A0V(list);
                            if (c41754Jmz == null) {
                            }
                            boolean z32 = false;
                            if (num == C0RG.A01) {
                            }
                            C39509IqC c39509IqC2 = (C39509IqC) abstractC40253J6q;
                            C37455Hqz.A04(c37455Hqz, new C39509IqC(jze != null ? new JZE(jze.A01, jze.A02, jze.A00, AbstractC22359AkK.A1a(c37455Hqz.A0Y)) : null, c39509IqC2.A01, z32, c39509IqC2.A02), false);
                        }
                    }
                }
            } else {
                str = null;
            }
            num = null;
            boolean z322 = false;
            if (num == C0RG.A01) {
            }
            C39509IqC c39509IqC22 = (C39509IqC) abstractC40253J6q;
            C37455Hqz.A04(c37455Hqz, new C39509IqC(jze != null ? new JZE(jze.A01, jze.A02, jze.A00, AbstractC22359AkK.A1a(c37455Hqz.A0Y)) : null, c39509IqC22.A01, z322, c39509IqC22.A02), false);
        }
        return C0Es.A00;
    }

    public static Object A07(Object obj, Object obj2) {
        HT9 ht9 = (HT9) obj2;
        AbstractC40108J0x abstractC40108J0x = (AbstractC40108J0x) obj;
        if (abstractC40108J0x instanceof C39484Ipn) {
            Fragment fragment = (Fragment) ht9.A00;
            C39484Ipn c39484Ipn = (C39484Ipn) abstractC40108J0x;
            AbstractC40491JGk.A00(fragment).A0J(c39484Ipn.A00, new KOL(fragment, 5), c39484Ipn.A01, null, c39484Ipn.A02);
        } else if (abstractC40108J0x instanceof C39483Ipm) {
            String str = ((C39483Ipm) abstractC40108J0x).A00;
            Fragment fragment2 = (Fragment) ht9.A00;
            C39645IsZ c39645IsZA00 = AbstractC40491JGk.A00(fragment2);
            C21479AOh c21479AOh = new C21479AOh(str, fragment2, 4);
            InterfaceC44183KsR interfaceC44183KsR = c39645IsZA00.A01;
            if (interfaceC44183KsR != null) {
                KO1.A00(c39645IsZA00.requireContext(), EnumC56830SXs.A04, c21479AOh, interfaceC44183KsR, c39645IsZA00.A08);
            }
        } else if (abstractC40108J0x instanceof C39482Ipl) {
            String str2 = ((C39482Ipl) abstractC40108J0x).A00;
            if (str2 != null) {
                Fragment fragment3 = (Fragment) ht9.A00;
                AbstractC40491JGk.A00(fragment3).A0L(str2, AbstractC36435HSq.A1L(fragment3, 19));
            }
        } else if (!(abstractC40108J0x instanceof C39485Ipo)) {
            throw C18N.A16();
        }
        InspirationViewModel inspirationViewModel = (InspirationViewModel) ((C39625IsF) ht9.A00).A01.getValue();
        C24750yX.A0G(abstractC40108J0x, 0);
        C0WC c0wc = inspirationViewModel.A0B;
        if (C24750yX.areEqual(c0wc.getValue(), abstractC40108J0x)) {
            while (!c0wc.AH4(c0wc.getValue(), C39485Ipo.A00)) {
            }
        }
        return C0Es.A00;
    }

    public static Object A08(Object obj, Object obj2) {
        C39656Isk c39656Isk = (C39656Isk) ((HT9) obj2).A00;
        J1D j1d = ((C41903JrO) obj).A00;
        if (j1d instanceof C39675It3) {
            c39656Isk.A0E(new C43334Kdb(c39656Isk, null, 40));
        } else {
            String str = "nuxViewModel";
            if (j1d instanceof C39674It2) {
                if (((C39674It2) j1d).A00) {
                    C41854JqZ.A00(c39656Isk.A07, AbstractC22351AkC.A00(665));
                }
                C37465HrF c37465HrF = c39656Isk.A0G;
                if (c37465HrF != null) {
                    c37465HrF.A0G(false);
                    C37455Hqz c37455Hqz = c39656Isk.A0A;
                    if (c37455Hqz == null) {
                        str = "viewModel";
                    } else {
                        c37455Hqz.A0D();
                        InterfaceC880948m interfaceC880948m = c39656Isk.A0O;
                        if (interfaceC880948m != null) {
                            interfaceC880948m.ADv(null);
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            if (j1d instanceof C39677It5) {
                C37465HrF c37465HrF2 = c39656Isk.A0G;
                if (c37465HrF2 != null) {
                    c37465HrF2.A0E();
                    InterfaceC880948m interfaceC880948m2 = c39656Isk.A0O;
                    if (interfaceC880948m2 != null) {
                        interfaceC880948m2.ADv(null);
                    }
                    C41854JqZ.A01(c39656Isk.A07, "dropped_off_from_nux_screen");
                    c39656Isk.A0A();
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:331:0x03b8, code lost:
    
        r12 = r2.A05;
        r11 = p000X.AnonymousClass177.A1S(r12);
        r17 = r12.iterator();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x03c7, code lost:
    
        if (r17.hasNext() == false) goto L431;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x03c9, code lost:
    
        r3 = r17.next();
        r16 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x03cf, code lost:
    
        if (r4 < 0) goto L425;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x03d1, code lost:
    
        r3 = (p000X.C40315J9k) r3;
        r15 = r2.A04;
        r14 = r2.A02;
        r13 = java.lang.Integer.valueOf(r4);
        r10 = p000X.AnonymousClass001.A1O(r4 % 2);
        p000X.C24750yX.A0G(r3, 0);
        r9 = r3.A00;
        r8 = r3.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x03e9, code lost:
    
        if (r8 != null) goto L433;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x03eb, code lost:
    
        r8 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x03ed, code lost:
    
        r3 = r3.A01;
        p000X.C24750yX.A0G(r9, 1);
        r4 = new p000X.C39455IpJ(r9, r15, false);
        r4.A04 = r9;
        r4.A03 = r8;
        r4.A06 = r10;
        r4.A02 = r3;
        r4.A05 = r15;
        r4.A00 = r14;
        r4.A01 = r13;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r11.add(r4);
        r4 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x040d, code lost:
    
        r13 = r2.A00.A00();
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0413, code lost:
    
        if (r13 != false) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0419, code lost:
    
        if (r7.isEmpty() == false) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x041f, code lost:
    
        if (r11.isEmpty() != false) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0429, code lost:
    
        if (p000X.C24750yX.areEqual(r2.A04, "featured_characters") != false) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x042b, code lost:
    
        r18 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x042d, code lost:
    
        r10 = r2.A04;
        r3 = p000X.C24750yX.areEqual(r10, "RECENTS_SECTION_ID");
        r8 = r2.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0437, code lost:
    
        if (r3 == false) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0439, code lost:
    
        r8 = A00(r8, r10, p000X.C18N.A0t(r0.A00, 2132018470), r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0448, code lost:
    
        if (r13 == false) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x044a, code lost:
    
        r4 = new p000X.C39452IpG("recents_ais_list", "RECENTS_SECTION_ID", true);
        r4.A00 = "recents_ais_list";
        r4.A01 = "RECENTS_SECTION_ID";
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0454, code lost:
    
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r2 = p000X.C24750yX.A07(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x045a, code lost:
    
        if (r18 == false) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x045c, code lost:
    
        r5.add(r8);
        r5.addAll(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0464, code lost:
    
        r3 = p000X.TSj.A01(p000X.AbstractC12100Xa.A0p(r7, 8));
        p000X.C24750yX.A0G(r3, 3);
        r4 = new p000X.C39453IpH("recents_ais_list", "RECENTS_SECTION_ID", true);
        r4.A00 = "recents_ais_list";
        r4.A01 = "RECENTS_SECTION_ID";
        r4.A02 = r3;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x047f, code lost:
    
        r4 = p000X.EnumC56818SXa.A0J;
        r2 = java.lang.String.valueOf(r2.A03);
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x0488, code lost:
    
        if (r8 != r4) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x048a, code lost:
    
        r8 = A00(r8, r10, r2, r12);
        r2 = p000X.AbstractC12100Xa.A0p(r11, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0493, code lost:
    
        r8 = A00(r8, r10, r2, r6);
        r2 = p000X.AbstractC12100Xa.A0p(r7, 6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A09(Object obj, Object obj2) {
        ArrayList arrayListA0t;
        InterfaceC60214UDw interfaceC60214UDwA01;
        Object value;
        C41772JnI c41772JnIA00;
        C39450IpE c39450IpE;
        ArrayList arrayListA1S;
        HT9 ht9 = (HT9) obj;
        C41904JrQ c41904JrQ = (C41904JrQ) obj2;
        InterfaceC60214UDw<C41974Jss> interfaceC60214UDwA012 = TSj.A01(c41904JrQ.A02.values());
        ArrayList<C41974Jss> arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj3 : interfaceC60214UDwA012) {
            C41974Jss c41974Jss = (C41974Jss) obj3;
            if (c41974Jss.A00.A00() || !c41974Jss.A06.isEmpty() || !c41974Jss.A05.isEmpty()) {
                AbstractC22358AkJ.A1V(c41974Jss.A04, "featured_characters", obj3, arrayListA0t2);
            }
        }
        C37448Hqp c37448Hqp = (C37448Hqp) ht9.A00;
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t2);
        for (C41974Jss c41974Jss2 : arrayListA0t2) {
            arrayListA1S2.add(A00(c41974Jss2.A02, c41974Jss2.A04, AbstractC41135Jck.A01(c37448Hqp.A00, c41974Jss2), c41974Jss2.A06));
        }
        InterfaceC60214UDw interfaceC60214UDwA013 = TSj.A01(arrayListA1S2);
        int iOrdinal = c37448Hqp.A02.A04.ordinal();
        if (iOrdinal == 0) {
            arrayListA0t = AnonymousClass001.A0t();
            loop12: for (C41974Jss c41974Jss3 : interfaceC60214UDwA012) {
                InterfaceC60216UDy interfaceC60216UDy = c41974Jss3.A06;
                ArrayList arrayListA1S3 = AnonymousClass177.A1S(interfaceC60216UDy);
                Iterator<E> it = interfaceC60216UDy.iterator();
                boolean z = false;
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        break loop12;
                    }
                    C40355JAy c40355JAy = (C40355JAy) next;
                    arrayListA1S3.add(AbstractC41135Jck.A00(c40355JAy, c41974Jss3.A02, Integer.valueOf(i), c41974Jss3.A04, c40355JAy.A0B, AnonymousClass001.A1O(i % 2)));
                    i = i2;
                }
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            interfaceC60214UDwA01 = TSj.A01(arrayListA0t);
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    arrayListA0t = AnonymousClass001.A0t();
                    for (C41974Jss c41974Jss4 : interfaceC60214UDwA012) {
                        String str = c41974Jss4.A04;
                        if (C24750yX.areEqual(str, "featured_characters")) {
                            InterfaceC60216UDy<C40355JAy> interfaceC60216UDy2 = c41974Jss4.A06;
                            ArrayList arrayListA1S4 = AnonymousClass177.A1S(interfaceC60216UDy2);
                            for (C40355JAy c40355JAy2 : interfaceC60216UDy2) {
                                C24750yX.A0G(c40355JAy2, 0);
                                String str2 = c40355JAy2.A07;
                                String str3 = c40355JAy2.A0B;
                                J9J j9j = c40355JAy2.A01;
                                String str4 = j9j != null ? j9j.A00 : null;
                                String str5 = c40355JAy2.A09;
                                int i3 = c40355JAy2.A00;
                                boolean z2 = c40355JAy2.A0I;
                                String str6 = c40355JAy2.A0A;
                                String str7 = c40355JAy2.A0E;
                                JAR jar = c40355JAy2.A02;
                                String str8 = jar.A00;
                                String str9 = jar.A02;
                                boolean z3 = c40355JAy2.A0G;
                                String str10 = c40355JAy2.A0C;
                                boolean z4 = c40355JAy2.A0K;
                                InterfaceC60216UDy interfaceC60216UDy3 = c40355JAy2.A0F;
                                boolean z5 = c40355JAy2.A0J;
                                C24750yX.A0G(str2, 1);
                                C18O.A1M(str3, 2, str5);
                                C24750yX.A0G(str8, 10);
                                C39456IpK c39456IpK = new C39456IpK(str2, "featured_characters", true);
                                c39456IpK.A05 = str2;
                                c39456IpK.A07 = str3;
                                c39456IpK.A01 = str4;
                                c39456IpK.A04 = str5;
                                c39456IpK.A00 = i3;
                                c39456IpK.A0D = z2;
                                c39456IpK.A06 = str6;
                                c39456IpK.A0A = str7;
                                c39456IpK.A08 = "featured_characters";
                                c39456IpK.A02 = str8;
                                c39456IpK.A03 = str9;
                                c39456IpK.A0C = z3;
                                c39456IpK.A09 = str10;
                                c39456IpK.A0F = z4;
                                c39456IpK.A0B = interfaceC60216UDy3;
                                c39456IpK.A0E = z5;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA1S4.add(c39456IpK);
                            }
                            EnumC39956Ixd enumC39956Ixd = c41974Jss4.A00;
                            if (enumC39956Ixd.A00()) {
                                C39452IpG c39452IpG = new C39452IpG("featured_characters", "featured_characters", true);
                                c39452IpG.A00 = "featured_characters";
                                c39452IpG.A01 = "featured_characters";
                                c39450IpE = c39452IpG;
                            } else {
                                C41908JrX c41908JrX = c41974Jss4.A01;
                                JZP jzp = new JZP(enumC39956Ixd, "featured_characters", "", c41908JrX.A00, c41908JrX.A01);
                                InterfaceC60214UDw interfaceC60214UDwA014 = TSj.A01(arrayListA1S4);
                                C24750yX.A0G(interfaceC60214UDwA014, 2);
                                C39450IpE c39450IpE2 = new C39450IpE("featured_characters", "featured_characters", true);
                                c39450IpE2.A00 = jzp;
                                c39450IpE2.A01 = interfaceC60214UDwA014;
                                c39450IpE = c39450IpE2;
                            }
                        } else {
                            boolean zAreEqual = C24750yX.areEqual(str, "RECENTS_SECTION_ID");
                            boolean zA00 = c41974Jss4.A00.A00();
                            if (zAreEqual) {
                                if (zA00 || !c41974Jss4.A06.isEmpty()) {
                                    EnumC56818SXa enumC56818SXa = c41974Jss4.A02;
                                    String strA01 = AbstractC41135Jck.A01(c37448Hqp.A00, c41974Jss4);
                                    InterfaceC60216UDy interfaceC60216UDy4 = c41974Jss4.A06;
                                    arrayListA0t.add(A00(enumC56818SXa, str, strA01, interfaceC60216UDy4));
                                    if (zA00) {
                                        C39452IpG c39452IpG2 = new C39452IpG("recents_ais_list", "RECENTS_SECTION_ID", true);
                                        c39452IpG2.A00 = "recents_ais_list";
                                        c39452IpG2.A01 = "RECENTS_SECTION_ID";
                                        c39450IpE = c39452IpG2;
                                    } else {
                                        List<C40355JAy> listA0p = AbstractC12100Xa.A0p(interfaceC60216UDy4, 8);
                                        arrayListA1S = AnonymousClass177.A1S(listA0p);
                                        for (C40355JAy c40355JAy3 : listA0p) {
                                            C24750yX.A0G(c40355JAy3, 0);
                                            String str11 = c40355JAy3.A07;
                                            J9J j9j2 = c40355JAy3.A01;
                                            String str12 = j9j2 != null ? j9j2.A00 : null;
                                            String str13 = c40355JAy3.A09;
                                            String str14 = c40355JAy3.A0A;
                                            String str15 = c40355JAy3.A08;
                                            C18O.A1L(str11, 1, str13);
                                            C39454IpI c39454IpI = new C39454IpI(str11, "RECENTS_SECTION_ID", true);
                                            c39454IpI.A03 = str11;
                                            c39454IpI.A00 = str12;
                                            c39454IpI.A02 = str13;
                                            c39454IpI.A04 = str14;
                                            c39454IpI.A01 = str15;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA1S.add(c39454IpI);
                                        }
                                        arrayListA0t.addAll(arrayListA1S);
                                    }
                                }
                            } else if (zA00 || !c41974Jss4.A06.isEmpty()) {
                                EnumC56818SXa enumC56818SXa2 = c41974Jss4.A02;
                                String strA012 = AbstractC41135Jck.A01(c37448Hqp.A00, c41974Jss4);
                                InterfaceC60216UDy interfaceC60216UDy5 = c41974Jss4.A06;
                                arrayListA0t.add(A00(enumC56818SXa2, str, strA012, interfaceC60216UDy5));
                                List listA0p2 = AbstractC12100Xa.A0p(interfaceC60216UDy5, 6);
                                arrayListA1S = AnonymousClass177.A1S(listA0p2);
                                int i4 = 0;
                                for (Object obj4 : listA0p2) {
                                    int i5 = i4 + 1;
                                    if (i4 >= 0) {
                                        C40355JAy c40355JAy4 = (C40355JAy) obj4;
                                        arrayListA1S.add(AbstractC41135Jck.A00(c40355JAy4, enumC56818SXa2, Integer.valueOf(i4), str, c40355JAy4.A0B, AnonymousClass001.A1O(i4 % 2)));
                                        i4 = i5;
                                    }
                                }
                                arrayListA0t.addAll(arrayListA1S);
                            }
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(c39450IpE);
                    }
                    interfaceC60214UDwA01 = TSj.A01(arrayListA0t);
                } else {
                    if (iOrdinal != 3) {
                        throw C18N.A16();
                    }
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    for (C41974Jss c41974Jss5 : interfaceC60214UDwA012) {
                        String str16 = c41974Jss5.A04;
                        EnumC56818SXa enumC56818SXa3 = c41974Jss5.A02;
                        String strValueOf = String.valueOf(c41974Jss5.A03);
                        InterfaceC60216UDy interfaceC60216UDy6 = c41974Jss5.A06;
                        C39458IpM c39458IpMA00 = A00(enumC56818SXa3, str16, strValueOf, interfaceC60216UDy6);
                        ArrayList arrayListA1S5 = AnonymousClass177.A1S(interfaceC60216UDy6);
                        int i6 = 0;
                        for (Object obj5 : interfaceC60216UDy6) {
                            int i7 = i6 + 1;
                            if (i6 >= 0) {
                                C40355JAy c40355JAy5 = (C40355JAy) obj5;
                                arrayListA1S5.add(AbstractC41135Jck.A00(c40355JAy5, enumC56818SXa3, Integer.valueOf(i6), str16, c40355JAy5.A0B, false));
                                i6 = i7;
                            }
                        }
                        if (c41974Jss5.A00.A00() || !arrayListA1S5.isEmpty()) {
                            if (!C24750yX.areEqual(str16, "featured_characters")) {
                                arrayListA0t3.add(c39458IpMA00);
                                arrayListA0t3.addAll(arrayListA1S5);
                            }
                        }
                    }
                    interfaceC60214UDwA01 = TSj.A01(arrayListA0t3);
                }
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            ArrayList<C41974Jss> arrayListA0t4 = AnonymousClass001.A0t();
            for (Object obj6 : interfaceC60214UDwA012) {
                C41974Jss c41974Jss6 = (C41974Jss) obj6;
                if (c41974Jss6.A00.A00() || !c41974Jss6.A06.isEmpty()) {
                    AbstractC22358AkJ.A1V(c41974Jss6.A04, "featured_characters", obj6, arrayListA0t4);
                }
            }
            ArrayList arrayListA1S6 = AnonymousClass177.A1S(arrayListA0t4);
            for (C41974Jss c41974Jss7 : arrayListA0t4) {
                EnumC39956Ixd enumC39956Ixd2 = c41974Jss7.A00;
                String str17 = c41974Jss7.A04;
                String strA013 = AbstractC41135Jck.A01(c37448Hqp.A00, c41974Jss7);
                C41908JrX c41908JrX2 = c41974Jss7.A01;
                JZP jzp2 = new JZP(enumC39956Ixd2, str17, strA013, c41908JrX2.A00, c41908JrX2.A01);
                InterfaceC60216UDy interfaceC60216UDy7 = c41974Jss7.A06;
                ArrayList arrayListA1S7 = AnonymousClass177.A1S(interfaceC60216UDy7);
                int i8 = 0;
                for (Object obj7 : interfaceC60216UDy7) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C40355JAy c40355JAy6 = (C40355JAy) obj7;
                    arrayListA1S7.add(AbstractC41135Jck.A00(c40355JAy6, c41974Jss7.A02, Integer.valueOf(i8), str17, c40355JAy6.A0B, AnonymousClass001.A1O(i8 % 2)));
                    i8 = i9;
                }
                InterfaceC60214UDw interfaceC60214UDwA015 = TSj.A01(arrayListA1S7);
                C24750yX.A0G(interfaceC60214UDwA015, 2);
                String str18 = jzp2.A02;
                C39451IpF c39451IpF = new C39451IpF(str18, str18, false);
                c39451IpF.A00 = jzp2;
                c39451IpF.A01 = interfaceC60214UDwA015;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1S6.add(c39451IpF);
            }
            interfaceC60214UDwA01 = TSj.A01(arrayListA1S6);
        }
        C0WC c0wc = c37448Hqp.A04;
        do {
            value = c0wc.getValue();
            C41772JnI c41772JnI = (C41772JnI) value;
            EnumC39956Ixd enumC39956Ixd3 = c41904JrQ.A00;
            int i10 = c41772JnI.A03;
            int i11 = c41772JnI.A02;
            boolean z6 = c41772JnI.A08;
            int i12 = c41772JnI.A00;
            String str19 = c41772JnI.A05;
            int i13 = c41772JnI.A01;
            C18P.A1I(interfaceC60214UDwA013, interfaceC60214UDwA01);
            c41772JnIA00 = C41772JnI.A00(enumC39956Ixd3, interfaceC60214UDwA013, interfaceC60214UDwA01, i10, i11);
            c41772JnIA00.A08 = z6;
            c41772JnIA00.A00 = i12;
            c41772JnIA00.A05 = str19;
            c41772JnIA00.A01 = i13;
        } while (!AbstractC36436HSr.A1Z(value, c41772JnIA00, c0wc));
        return C0Es.A00;
    }

    public static Object A0A(Object obj, Object obj2) {
        HT9 ht9 = (HT9) obj;
        AbstractC40101J0q abstractC40101J0q = (AbstractC40101J0q) obj2;
        if (abstractC40101J0q instanceof C39445Ip9) {
            AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) ht9.A00;
            InterfaceC22272Ais.A00.A00(abstractC37438Hqe.requireContext(), abstractC37438Hqe.A09(), C0RG.A01, C0RG.A1G, ((C39445Ip9) abstractC40101J0q).A00);
        } else if (abstractC40101J0q instanceof C39446IpA) {
            AbstractC37438Hqe abstractC37438Hqe2 = (AbstractC37438Hqe) ht9.A00;
            HUP hupA00 = HUP.A00(((C39446IpA) abstractC40101J0q).A00, abstractC37438Hqe2, 42);
            C42766KKn c42766KKn = new C42766KKn();
            c42766KKn.A00 = hupA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Context contextRequireContext = abstractC37438Hqe2.requireContext();
            AnonymousClass473 anonymousClass473 = ((C42767KKo) abstractC37438Hqe2.A07()).A00.A01;
            C49952O5p c49952O5p = new C49952O5p(0.75f, false);
            EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
            LFq lFq = LG4.A0b;
            MJA mja = LG4.A0Y;
            MJ6 mj6 = LG4.A0a;
            AbstractC47449MiJ.A00(contextRequireContext, AbstractC44828L7k.A01(null, CdsBottomSheetDimmingBehaviour.Default.A00, mja, null, LEA.A03, mj6, lFq, c49952O5p, enumC39955Ixc, null, null, false, true), c42766KKn, anonymousClass473, C43526Kgt.A00);
        } else {
            if (!(abstractC40101J0q instanceof C39447IpB)) {
                throw C18N.A16();
            }
            ((AbstractC39424Ioo) ht9.A00).A0H(null);
        }
        return C0Es.A00;
    }

    public static Object A0B(Object obj, Object obj2) {
        Object value;
        Object obj3;
        JAS jas;
        InterfaceC44180KsO interfaceC44180KsO = (InterfaceC44180KsO) obj2;
        C0WC c0wc = ((CanvasIcebreakersViewModel) ((HT9) obj).A00).A0A;
        do {
            value = c0wc.getValue();
            JAS jas2 = (JAS) value;
            if (interfaceC44180KsO instanceof C42847KNs) {
                C42847KNs c42847KNs = (C42847KNs) interfaceC44180KsO;
                List list = c42847KNs.A01;
                J90 j90 = c42847KNs.A00;
                C18P.A1I(list, j90);
                C42847KNs c42847KNs2 = new C42847KNs();
                c42847KNs2.A01 = list;
                c42847KNs2.A00 = j90;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj3 = c42847KNs2;
            } else {
                obj3 = interfaceC44180KsO instanceof C42849KNu ? C42849KNu.A00 : C42848KNt.A00;
            }
            C42848KNt c42848KNt = (InterfaceC44180KsO) obj3;
            ImageAspectRatio imageAspectRatio = jas2.A00;
            String str = jas2.A02;
            boolean z = jas2.A03;
            boolean z2 = jas2.A04;
            AbstractC93764aE.A13(c42848KNt, imageAspectRatio, str);
            jas = new JAS();
            jas.A01 = c42848KNt;
            jas.A00 = imageAspectRatio;
            jas.A02 = str;
            jas.A03 = z;
            jas.A04 = z2;
        } while (!AbstractC36436HSr.A1Z(value, jas, c0wc));
        return C0Es.A00;
    }

    public static Object A0C(Object obj, Object obj2) {
        C23154Ay6 c23154Ay6 = (C23154Ay6) ((HT9) obj).A00;
        C24750yX.A0G((IFC) obj2, 0);
        float f = r8.A00 / 127.0f;
        C0WC c0wc = c23154Ay6.A0V;
        AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C43312Kcz(c23154Ay6, null, f, (C24750yX.areEqual(((C22606AoP) c0wc.getValue()).A08, C25866CHm.A00) || C24750yX.areEqual(((C22606AoP) c0wc.getValue()).A08, C25868CHo.A00)) ? r8.A01 / 127.0f : 0.0f, 1), AbstractC36435HSq.A1O(c23154Ay6), 2);
        return C0Es.A00;
    }

    public static Object A0D(Object obj, Object obj2) {
        C57442hm c57442hm;
        EnumC57432hl enumC57432hl;
        HT9 ht9 = (HT9) obj;
        int i = JJG.A00[((JZL) obj2).A00.ordinal()];
        if (i == 1) {
            c57442hm = (C57442hm) C273418w.A0D(((C41597JkD) ht9.A00).A01);
            enumC57432hl = EnumC57432hl.NO_BALANCE;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw C18N.A16();
                }
                return C0Es.A00;
            }
            c57442hm = (C57442hm) C273418w.A0D(((C41597JkD) ht9.A00).A01);
            enumC57432hl = EnumC57432hl.FULL_BALANCE;
        }
        Function2 function2 = c57442hm.A00;
        if (function2 != null) {
            function2.invoke(enumC57432hl, "");
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0E(Object obj, Object obj2) {
        Object value;
        C41759Jn4 c41759Jn4;
        AbstractC40107J0w abstractC40107J0w;
        String str;
        List listA07;
        InterfaceC44180KsO interfaceC44180KsO = (InterfaceC44180KsO) obj2;
        InspirationViewModel inspirationViewModel = (InspirationViewModel) ((HT9) obj).A00;
        C0WC c0wc = inspirationViewModel.A0C;
        do {
            value = c0wc.getValue();
            c41759Jn4 = (C41759Jn4) value;
            if (interfaceC44180KsO instanceof C42845KNq) {
                List<C40955JZk> list = ((C42845KNq) interfaceC44180KsO).A00;
                ArrayList arrayListA1S = AnonymousClass177.A1S(list);
                for (C40955JZk c40955JZk : list) {
                    EnumC39811IvI enumC39811IvI = c40955JZk.A01;
                    if (enumC39811IvI == EnumC39811IvI.A02) {
                        if (!inspirationViewModel.A0F) {
                            listA07 = C17700kr.A00;
                        } else if (AnonymousClass001.A1O(AbstractC08530Ft.A00(inspirationViewModel.A01, AbstractC93724aA.A00(5)))) {
                            Cursor cursorA01 = C09J.A01(inspirationViewModel.A01.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, "datetaken DESC", null, null, 1282204910);
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            if (cursorA01 != null) {
                                try {
                                    int columnIndexOrThrow = cursorA01.getColumnIndexOrThrow("_data");
                                    while (cursorA01.moveToNext() && arrayListA0t.size() < inspirationViewModel.A00) {
                                        String string = cursorA01.getString(columnIndexOrThrow);
                                        C24750yX.A0F(string);
                                        if (!AbstractC18130li.A0V(string, "Screenshots", false)) {
                                            Uri uriFromFile = Uri.fromFile(AnonymousClass001.A0G(cursorA01.getString(columnIndexOrThrow)));
                                            C24750yX.A0F(uriFromFile);
                                            arrayListA0t.add(uriFromFile);
                                        }
                                    }
                                    cursorA01.close();
                                } finally {
                                }
                            }
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            arrayListA0t2.add(new C41774JnK(null, C0RG.A0C, "", "", null, null, null, null, null));
                            ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t);
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                arrayListA1S2.add(new C41774JnK((Uri) it.next(), C0RG.A01, "", "", null, null, null, null, null));
                            }
                            arrayListA0t2.addAll(arrayListA1S2);
                            listA07 = arrayListA0t2;
                        } else {
                            listA07 = C24750yX.A07(new C41774JnK(null, C0RG.A0N, "", "", null, null, null, null, null));
                        }
                        EnumC39904Iwn enumC39904Iwn = c40955JZk.A02;
                        String str2 = c40955JZk.A04;
                        String str3 = c40955JZk.A06;
                        String str4 = c40955JZk.A05;
                        int i = c40955JZk.A00;
                        Integer num = c40955JZk.A03;
                        AbstractC165617oR.A1U(enumC39811IvI, 6, listA07);
                        c40955JZk = new C40955JZk();
                        c40955JZk.A02 = enumC39904Iwn;
                        c40955JZk.A04 = str2;
                        c40955JZk.A06 = str3;
                        c40955JZk.A05 = str4;
                        c40955JZk.A00 = i;
                        c40955JZk.A01 = enumC39811IvI;
                        c40955JZk.A03 = num;
                        c40955JZk.A07 = listA07;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    arrayListA1S.add(c40955JZk);
                }
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                for (Object obj3 : arrayListA1S) {
                    C40955JZk c40955JZk2 = (C40955JZk) obj3;
                    if (c40955JZk2.A03 == C0RG.A01 && !c40955JZk2.A07.isEmpty()) {
                        arrayListA0t3.add(obj3);
                    }
                }
                ArrayList<C40955JZk> arrayListA0t4 = AnonymousClass001.A0t();
                for (Object obj4 : arrayListA1S) {
                    C40955JZk c40955JZk3 = (C40955JZk) obj4;
                    if (c40955JZk3.A03 == C0RG.A00 && !c40955JZk3.A07.isEmpty()) {
                        arrayListA0t4.add(obj4);
                    }
                }
                C40955JZk c40955JZk4 = (C40955JZk) AbstractC12100Xa.A0V(arrayListA0t3);
                String str5 = c40955JZk4 != null ? c40955JZk4.A06 : null;
                C09H c09hA1O = AbstractC16950jO.A1O();
                ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayListA0t4);
                int i2 = 0;
                for (C40955JZk c40955JZk5 : arrayListA0t4) {
                    int i3 = i2 + 1;
                    if (i3 < arrayListA0t4.size() || str5 == null) {
                        str = null;
                    } else {
                        str = str5;
                        if (str5.length() == 0) {
                        }
                    }
                    C24750yX.A0G(c40955JZk5, 2);
                    C39478Iph c39478Iph = new C39478Iph();
                    ((AbstractC40180J3u) c39478Iph).A00 = i2;
                    ((AbstractC40180J3u) c39478Iph).A01 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39478Iph.A00 = c40955JZk5;
                    c39478Iph.A01 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1S3.add(c39478Iph);
                    i2 = i3;
                }
                c09hA1O.addAll(arrayListA1S3);
                ArrayList arrayListA1S4 = AnonymousClass177.A1S(arrayListA0t3);
                Iterator it2 = arrayListA0t3.iterator();
                int i4 = i2;
                while (it2.hasNext()) {
                    List<C41774JnK> list2 = ((C40955JZk) it2.next()).A07;
                    ArrayList arrayListA1S5 = AnonymousClass177.A1S(list2);
                    for (C41774JnK c41774JnK : list2) {
                        C24750yX.A0G(c41774JnK, 2);
                        C39477Ipg c39477Ipg = new C39477Ipg();
                        ((AbstractC40180J3u) c39477Ipg).A00 = i4;
                        c39477Ipg.A01 = false;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c39477Ipg.A00 = c41774JnK;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA1S5.add(c39477Ipg);
                        i4++;
                    }
                    arrayListA1S4.add(Boolean.valueOf(c09hA1O.addAll(arrayListA1S5)));
                }
                C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O);
                int iIntValue = Integer.valueOf(i2).intValue();
                C39479Ipi c39479Ipi = new C39479Ipi();
                c39479Ipi.A01 = c09hA1P;
                c39479Ipi.A00 = iIntValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC40107J0w = c39479Ipi;
            } else {
                abstractC40107J0w = interfaceC44180KsO instanceof C42849KNu ? C39481Ipk.A00 : C39480Ipj.A00;
            }
        } while (!c0wc.AH4(value, C41759Jn4.A00(abstractC40107J0w, c41759Jn4.A01, c41759Jn4.A04, c41759Jn4.A02, c41759Jn4.A03)));
        return C0Es.A00;
    }

    public static Object A0F(Object obj, Object obj2) {
        Object value;
        JZX jzx;
        HT9 ht9 = (HT9) obj;
        C41904JrQ c41904JrQ = (C41904JrQ) obj2;
        InterfaceC60214UDw interfaceC60214UDwA01 = TSj.A01(c41904JrQ.A02.values());
        ArrayList<C41974Jss> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj3 : interfaceC60214UDwA01) {
            C41974Jss c41974Jss = (C41974Jss) obj3;
            if (c41974Jss.A00.A00() || !c41974Jss.A06.isEmpty()) {
                arrayListA0t.add(obj3);
            }
        }
        C37445Hqm c37445Hqm = (C37445Hqm) ht9.A00;
        ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
        for (C41974Jss c41974Jss2 : arrayListA0t) {
            arrayListA1S.add(A00(c41974Jss2.A02, c41974Jss2.A04, AbstractC41135Jck.A01(c37445Hqm.A00, c41974Jss2), c41974Jss2.A06));
        }
        InterfaceC60214UDw interfaceC60214UDwA012 = TSj.A01(arrayListA1S);
        ArrayList<C41974Jss> arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj4 : interfaceC60214UDwA01) {
            C41974Jss c41974Jss3 = (C41974Jss) obj4;
            if (c41974Jss3.A00.A00() || !c41974Jss3.A06.isEmpty()) {
                AbstractC22358AkJ.A1V(c41974Jss3.A04, "featured_characters", obj4, arrayListA0t2);
            }
        }
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t2);
        for (C41974Jss c41974Jss4 : arrayListA0t2) {
            EnumC39956Ixd enumC39956Ixd = c41974Jss4.A00;
            String str = c41974Jss4.A04;
            String strA01 = AbstractC41135Jck.A01(c37445Hqm.A00, c41974Jss4);
            C41908JrX c41908JrX = c41974Jss4.A01;
            JZP jzp = new JZP(enumC39956Ixd, str, strA01, c41908JrX.A00, c41908JrX.A01);
            InterfaceC60216UDy interfaceC60216UDy = c41974Jss4.A06;
            ArrayList arrayListA1S3 = AnonymousClass177.A1S(interfaceC60216UDy);
            int i = 0;
            for (Object obj5 : interfaceC60216UDy) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                C40355JAy c40355JAy = (C40355JAy) obj5;
                arrayListA1S3.add(AbstractC41135Jck.A00(c40355JAy, c41974Jss4.A02, Integer.valueOf(i), str, c40355JAy.A0B, AnonymousClass001.A1O(i % 2)));
                i = i2;
            }
            InterfaceC60214UDw interfaceC60214UDwA013 = TSj.A01(arrayListA1S3);
            C24750yX.A0G(interfaceC60214UDwA013, 2);
            String str2 = jzp.A02;
            C39451IpF c39451IpF = new C39451IpF(str2, str2, false);
            c39451IpF.A00 = jzp;
            c39451IpF.A01 = interfaceC60214UDwA013;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1S2.add(c39451IpF);
        }
        InterfaceC60214UDw interfaceC60214UDwA014 = TSj.A01(arrayListA1S2);
        C0WC c0wc = c37445Hqm.A04;
        do {
            value = c0wc.getValue();
            JZX jzx2 = (JZX) value;
            EnumC39956Ixd enumC39956Ixd2 = c41904JrQ.A00;
            int i3 = jzx2.A00;
            boolean z = jzx2.A05;
            C29X c29x = jzx2.A01;
            C18P.A1I(interfaceC60214UDwA012, interfaceC60214UDwA014);
            C24750yX.A0G(c29x, 5);
            jzx = new JZX();
            jzx.A02 = enumC39956Ixd2;
            jzx.A04 = interfaceC60214UDwA012;
            jzx.A03 = interfaceC60214UDwA014;
            jzx.A00 = i3;
            jzx.A05 = z;
            jzx.A01 = c29x;
        } while (!AbstractC36436HSr.A1Z(value, jzx, c0wc));
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0G(Object obj, Object obj2) {
        Object value;
        C40963JZs c40963JZs;
        boolean z;
        boolean z2;
        Object value2;
        C40963JZs c40963JZs2;
        boolean z3;
        Object value3;
        C39473Ipc c39473Ipc;
        HT9 ht9 = (HT9) obj;
        JZ2 jz2 = (JZ2) obj2;
        if (jz2 != null) {
            List list = jz2.A01;
            if (list.isEmpty()) {
                z2 = false;
                C41906JrU c41906JrU = (C41906JrU) AbstractC12100Xa.A0V(list);
                ImagineError imagineError = c41906JrU != null ? c41906JrU.A01 : null;
                if (z2) {
                    C0WC c0wc = ((CanvasCreationViewModel) ht9.A00).A0J;
                    do {
                        value = c0wc.getValue();
                        c40963JZs = (C40963JZs) value;
                        z = c40963JZs.A09 || (c40963JZs.A03.length() == 0 && jz2 == null);
                    } while (!c0wc.AH4(value, C40963JZs.A00(jz2, c40963JZs.A01, c40963JZs.A02, c40963JZs.A03, c40963JZs.A04, c40963JZs.A05, c40963JZs.A06, c40963JZs.A09, z, false, c40963JZs.A0B, z)));
                } else if (imagineError instanceof ImagineError.NoMEmuProfile) {
                    boolean z4 = ((CanvasCreationViewModel) ht9.A00).A0O;
                    CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) ht9.A00;
                    C0WC c0wc2 = canvasCreationViewModel.A0J;
                    boolean zA1S = AnonymousClass001.A1S(((C40963JZs) c0wc2.getValue()).A01);
                    do {
                        value2 = c0wc2.getValue();
                        c40963JZs2 = (C40963JZs) value2;
                        z3 = c40963JZs2.A09 || (c40963JZs2.A03.length() == 0 && c40963JZs2.A01 == null);
                    } while (!c0wc2.AH4(value2, C40963JZs.A00(c40963JZs2.A01, null, c40963JZs2.A02, c40963JZs2.A03, c40963JZs2.A04, c40963JZs2.A05, c40963JZs2.A06, c40963JZs2.A09, z3, !z4, c40963JZs2.A0B, z3)));
                    if (z4) {
                        C0WC c0wc3 = canvasCreationViewModel.A0I;
                        do {
                            value3 = c0wc3.getValue();
                            String string = ((C40963JZs) c0wc2.getValue()).A03.toString();
                            C24750yX.A0G(string, 1);
                            c39473Ipc = new C39473Ipc();
                            c39473Ipc.A00 = string;
                        } while (!AbstractC36436HSr.A1Z(value3, c39473Ipc, c0wc3));
                    } else if (zA1S) {
                        canvasCreationViewModel.A07.A01(new C41743Jmo(canvasCreationViewModel.A00.getString(2132026529), AbstractC36435HSq.A1M(canvasCreationViewModel, 3)));
                    }
                }
            } else {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((C41906JrU) it.next()).A02 != C0RG.A0C) {
                            z2 = false;
                            break;
                        }
                    }
                }
                z2 = true;
                C41906JrU c41906JrU2 = (C41906JrU) AbstractC12100Xa.A0V(list);
                if (c41906JrU2 != null) {
                }
                if (z2) {
                }
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0H(Object obj, Object obj2) {
        Object obj3;
        InterfaceC60216UDy interfaceC60216UDyA01;
        C0WC c0wc;
        Object value;
        EnumC39956Ixd enumC39956Ixd;
        Integer num;
        EnumC39986IyB enumC39986IyB;
        C25860CHg c25860CHg;
        InterfaceC50532OXf interfaceC50532OXf;
        Object obj4;
        Object obj5;
        JGU jgu = (JGU) obj2;
        boolean z = jgu instanceof C39433Iox;
        C27550CxI c27550CxI = (C27550CxI) ((HT9) obj).A00;
        ((C40907JXk) c27550CxI.A02.getValue()).A00(921185940, z ? "fetch_search_global_null_state_failed" : "fetch_search_global_null_state_success");
        if ((jgu instanceof C25860CHg) && (c25860CHg = (C25860CHg) jgu) != null && (interfaceC50532OXf = (InterfaceC50532OXf) c25860CHg.A00) != null && (obj4 = (InterfaceC44681L1p) interfaceC50532OXf.BAr()) != null) {
            obj3 = (InterfaceC44680L1o) ((HT4) obj4).A0L(-1650264007, C38145I9i.class, 83300126);
            if (obj3 != null && (obj5 = (InterfaceC44679L1n) ((HT4) obj3).A0L(107944136, C38144I9h.class, -1464462966)) != null) {
                ImmutableList immutableListA0b = ((HT4) obj5).A0b(-176556605, C38143I9g.class);
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
                Iterator<E> it = immutableListA0b.iterator();
                while (it.hasNext()) {
                    Object obj6 = (InterfaceC44677L1l) ((HT4) ((InterfaceC44678L1m) it.next())).A0T(C38142I9f.class, -1293539731);
                    if (obj6 != null) {
                        arrayListA0y.add(AbstractC165607oQ.A0H((HT4) obj6, IA9.class, -1409495869, 1197996566));
                    }
                }
                interfaceC60216UDyA01 = TSj.A01(arrayListA0y);
                if (interfaceC60216UDyA01 == null) {
                }
            }
            c0wc = c27550CxI.A06;
            do {
                value = c0wc.getValue();
                enumC39956Ixd = !interfaceC60216UDyA01.isEmpty() ? EnumC39956Ixd.A02 : EnumC39956Ixd.A09;
                if (obj3 != null || (enumC39986IyB = (EnumC39986IyB) ((HT4) obj3).A0h(EnumC39986IyB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -168137647)) == null) {
                    num = null;
                } else {
                    int iOrdinal = enumC39986IyB.ordinal();
                    num = iOrdinal != 1 ? iOrdinal != 2 ? null : C0RG.A01 : C0RG.A00;
                }
            } while (!c0wc.AH4(value, new C41909JrY(enumC39956Ixd, num, "", null, null, interfaceC60216UDyA01, false)));
            return C0Es.A00;
        }
        obj3 = null;
        interfaceC60216UDyA01 = U5H.A01;
        c0wc = c27550CxI.A06;
        do {
            value = c0wc.getValue();
            if (!interfaceC60216UDyA01.isEmpty()) {
            }
            if (obj3 != null) {
                num = null;
            }
        } while (!c0wc.AH4(value, new C41909JrY(enumC39956Ixd, num, "", null, null, interfaceC60216UDyA01, false)));
        return C0Es.A00;
    }

    public static Object A0I(Object obj, Object obj2) {
        HT9 ht9 = (HT9) obj;
        AbstractC40104J0t abstractC40104J0t = (AbstractC40104J0t) obj2;
        if (abstractC40104J0t instanceof C39470IpZ) {
            Fragment fragment = (Fragment) ht9.A00;
            C39470IpZ c39470IpZ = (C39470IpZ) abstractC40104J0t;
            AbstractC40489JGi.A00(fragment).A0J(c39470IpZ.A00, new KOL(fragment, 2), c39470IpZ.A01, null);
        } else if (abstractC40104J0t instanceof C39469IpY) {
            String str = ((C39469IpY) abstractC40104J0t).A00;
            Fragment fragment2 = (Fragment) ht9.A00;
            C39646Isa c39646IsaA00 = AbstractC40489JGi.A00(fragment2);
            C21479AOh c21479AOh = new C21479AOh(str, fragment2, 3);
            InterfaceC44183KsR interfaceC44183KsR = c39646IsaA00.A01;
            if (interfaceC44183KsR != null) {
                KO1.A00(c39646IsaA00.requireContext(), EnumC56830SXs.A04, c21479AOh, interfaceC44183KsR, c39646IsaA00.A09);
            }
        } else if (!(abstractC40104J0t instanceof C39468IpX) && !(abstractC40104J0t instanceof C39471Ipa)) {
            throw C18N.A16();
        }
        CanvasIcebreakersViewModel canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) ((C39624IsE) ht9.A00).A01.getValue();
        C24750yX.A0G(abstractC40104J0t, 0);
        C0WC c0wc = canvasIcebreakersViewModel.A09;
        if (C24750yX.areEqual(c0wc.getValue(), abstractC40104J0t)) {
            while (!c0wc.AH4(c0wc.getValue(), C39471Ipa.A00)) {
            }
        }
        return C0Es.A00;
    }

    public static Object A0J(Object obj, Object obj2) {
        Object value;
        C39449IpD c39449IpD;
        J9I j9i;
        Object value2;
        C40314J9j c40314J9j;
        Object value3;
        J9I j9i2;
        Object value4;
        C40314J9j c40314J9j2;
        HT9 ht9 = (HT9) obj;
        AbstractC40102J0r abstractC40102J0r = (AbstractC40102J0r) obj2;
        if (abstractC40102J0r instanceof C39448IpC) {
            C37460Hr5 c37460Hr5 = (C37460Hr5) ht9.A00;
            C0WC c0wc = c37460Hr5.A08;
            do {
                value3 = c0wc.getValue();
                String str = ((J9I) value3).A00;
                C24750yX.A0G(str, 1);
                j9i2 = new J9I();
                j9i2.A01 = false;
                j9i2.A00 = str;
            } while (!AbstractC36436HSr.A1Z(value3, j9i2, c0wc));
            C0WC c0wc2 = c37460Hr5.A07;
            do {
                value4 = c0wc2.getValue();
                C40314J9j c40314J9j3 = (C40314J9j) value4;
                String str2 = c40314J9j3.A00;
                String str3 = c40314J9j3.A01;
                C18P.A1I(str2, str3);
                c40314J9j2 = new C40314J9j();
                c40314J9j2.A02 = true;
                c40314J9j2.A00 = str2;
                c40314J9j2.A01 = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } while (!c0wc2.AH4(value4, c40314J9j2));
        } else {
            if (!(abstractC40102J0r instanceof C39449IpD)) {
                throw C18N.A16();
            }
            C37460Hr5 c37460Hr52 = (C37460Hr5) ht9.A00;
            C0WC c0wc3 = c37460Hr52.A08;
            do {
                value = c0wc3.getValue();
                c39449IpD = (C39449IpD) abstractC40102J0r;
                String str4 = c39449IpD.A00;
                C24750yX.A0G(str4, 1);
                j9i = new J9I();
                j9i.A01 = false;
                j9i.A00 = str4;
            } while (!AbstractC36436HSr.A1Z(value, j9i, c0wc3));
            C0WC c0wc4 = c37460Hr52.A07;
            do {
                value2 = c0wc4.getValue();
                String str5 = c39449IpD.A01;
                C18P.A1I(str5, str5);
                c40314J9j = new C40314J9j();
                c40314J9j.A02 = true;
                c40314J9j.A00 = str5;
                c40314J9j.A01 = str5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } while (!c0wc4.AH4(value2, c40314J9j));
        }
        return C0Es.A00;
    }

    public static Object A0K(Object obj, Object obj2) {
        C40979Ja9 c40979Ja9 = (C40979Ja9) ((HT9) obj).A00;
        if (C24750yX.areEqual(obj2, C141376jT.A00)) {
            if (c40979Ja9.A07.isEmpty()) {
                c40979Ja9.A02();
            } else {
                BTQ btq = (BTQ) ((J7T) C273418w.A0D(c40979Ja9.A05)).A03.get();
                ThreadKey threadKey = btq != null ? (ThreadKey) btq.A02 : null;
                c40979Ja9.A02();
                if (threadKey != null) {
                    c40979Ja9.A04(threadKey, null);
                }
            }
        } else {
            if (!C24750yX.areEqual(obj2, C82R.A00)) {
                throw C18N.A16();
            }
            BTQ btq2 = (BTQ) ((J7T) C273418w.A0D(c40979Ja9.A05)).A03.get();
            ThreadKey threadKey2 = btq2 != null ? (ThreadKey) btq2.A02 : null;
            c40979Ja9.A02();
            if (threadKey2 != null) {
                ((J7T) C273418w.A0D(c40979Ja9.A05)).A00(new BTQ(TriState.NO, threadKey2, (List) C17700kr.A00));
            }
        }
        return C0Es.A00;
    }

    public static Object A0L(Object obj, Object obj2) {
        Object value;
        C40963JZs c40963JZs;
        C17700kr c17700kr;
        CharSequence charSequence;
        boolean z;
        boolean z2;
        Object value2;
        C40963JZs c40963JZs2;
        List list;
        CharSequence charSequence2;
        boolean z3;
        boolean z4;
        HT9 ht9 = (HT9) obj;
        InterfaceC44180KsO interfaceC44180KsO = (InterfaceC44180KsO) obj2;
        if (interfaceC44180KsO instanceof C42846KNr) {
            C0WC c0wc = ((CanvasCreationViewModel) ht9.A00).A0J;
            do {
                value2 = c0wc.getValue();
                c40963JZs2 = (C40963JZs) value2;
                list = ((C42846KNr) interfaceC44180KsO).A00;
                charSequence2 = c40963JZs2.A03;
                z3 = c40963JZs2.A09;
                z4 = c40963JZs2.A0A;
            } while (!c0wc.AH4(value2, C40963JZs.A00(c40963JZs2.A00, c40963JZs2.A01, c40963JZs2.A02, charSequence2, c40963JZs2.A04, c40963JZs2.A05, list, z3, z4, c40963JZs2.A07, c40963JZs2.A0B, c40963JZs2.A08)));
        } else if ((interfaceC44180KsO instanceof C42849KNu) || (interfaceC44180KsO instanceof C42848KNt)) {
            C0WC c0wc2 = ((CanvasCreationViewModel) ht9.A00).A0J;
            do {
                value = c0wc2.getValue();
                c40963JZs = (C40963JZs) value;
                c17700kr = C17700kr.A00;
                charSequence = c40963JZs.A03;
                z = c40963JZs.A09;
                z2 = c40963JZs.A0A;
            } while (!c0wc2.AH4(value, C40963JZs.A00(c40963JZs.A00, c40963JZs.A01, c40963JZs.A02, charSequence, c40963JZs.A04, c40963JZs.A05, c17700kr, z, z2, c40963JZs.A07, c40963JZs.A0B, false)));
        } else if (!(interfaceC44180KsO instanceof C42847KNs) && !(interfaceC44180KsO instanceof C42845KNq)) {
            throw C18N.A16();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0183 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0184  */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.KNq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0M(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        C42848KNt c42848KNt;
        InterfaceC50532OXf interfaceC50532OXf;
        Object obj3;
        Object obj4;
        List listA0y;
        Integer num;
        InterfaceC44707L2p interfaceC44707L2p;
        HT9 ht9 = (HT9) obj2;
        if (C43306Kco.A02(2, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(ht9, interfaceC09350Kg, 2);
            }
        }
        Object obj5 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(obj5);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) ht9.A00;
            JGU jgu = (JGU) obj;
            if (jgu instanceof C25860CHg) {
                C25860CHg c25860CHg = (C25860CHg) jgu;
                if (c25860CHg != null && (interfaceC50532OXf = (InterfaceC50532OXf) c25860CHg.A00) != null && (obj3 = (L3F) interfaceC50532OXf.BAr()) != null && (obj4 = (L3E) ((HT4) obj3).A0L(-1873129234, IBF.class, 1075119865)) != null) {
                    ImmutableList immutableListA0c = ((HT4) obj4).A0c(947936814, IBE.class, 337802374);
                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                    Iterator it = immutableListA0c.iterator();
                    while (it.hasNext()) {
                        Object obj6 = (L3J) AbstractC165607oQ.A0H((HT4) ((L3D) it.next()), IBK.class, -1428005351, -2113240091);
                        C24750yX.A0G(obj6, 0);
                        HT4 ht4 = (HT4) obj6;
                        Object obj7 = (L3I) ht4.A0L(-309210225, IBJ.class, 2098717062);
                        if (obj7 != null) {
                            ImmutableList immutableListA0b = ((HT4) obj7).A0b(653371664, IBI.class);
                            listA0y = AbstractC22356AkH.A0y(immutableListA0b);
                            Iterator it2 = immutableListA0b.iterator();
                            while (it2.hasNext()) {
                                Object obj8 = (L3G) ((HT4) ((L3H) it2.next())).A0T(IBH.class, -917916040);
                                if (obj8 != null && (interfaceC44707L2p = (InterfaceC44707L2p) AbstractC165607oQ.A0H((HT4) obj8, C38175IAm.class, -999843202, -1159895265)) != null) {
                                    listA0y.add(AbstractC42037JuK.A03(interfaceC44707L2p));
                                }
                            }
                        } else {
                            listA0y = C17700kr.A00;
                        }
                        EnumC39904Iwn enumC39904IwnA00 = JH8.A00(ht4.A0m());
                        String strA0m = ht4.A0m();
                        if (strA0m == null) {
                            strA0m = "";
                        }
                        String strA0q = ht4.A0q();
                        if (strA0q == null) {
                            strA0q = "";
                        }
                        EnumC39811IvI enumC39811IvIA01 = AbstractC41137Jcm.A01(AbstractC36437HSs.A14(ht4, EnumC40014Iyd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 405059510));
                        String strA14 = AbstractC36437HSs.A14(ht4, EnumC39982Iy7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1309442089);
                        C24750yX.A0G(strA14, 0);
                        try {
                            String strA0t = AbstractC93754aD.A0t(strA14);
                            if (strA0t.equals("H_SCROLL")) {
                                num = C0RG.A00;
                            } else {
                                if (!strA0t.equals("V_SCROLL")) {
                                    throw AnonymousClass001.A0L(strA0t);
                                }
                                num = C0RG.A01;
                            }
                        } catch (IllegalArgumentException e) {
                            C18960nH.A0Q("ImagineCanvasResponse", e, AbstractC10760Rg.A0Z("Invalid layout type: ", strA14));
                            num = null;
                        }
                        arrayListA0y.add(new C40955JZk(enumC39811IvIA01, enumC39904IwnA00, num, strA0m, strA0q, null, listA0y, -1));
                    }
                    if (!arrayListA0y.isEmpty()) {
                        ?? c42845KNq = new C42845KNq();
                        c42845KNq.A00 = arrayListA0y;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c42848KNt = c42845KNq;
                    }
                    if (C43306Kco.A00(c42848KNt, c43306KcoA01, interfaceC17470kT, 1) == c0ay) {
                        return c0ay;
                    }
                }
            } else if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            c42848KNt = C42848KNt.A00;
            if (C43306Kco.A00(c42848KNt, c43306KcoA01, interfaceC17470kT, 1) == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj5);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0153 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0154  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [X.KNr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9, types: [X.0kr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0N(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        C42848KNt c42848KNt;
        InterfaceC50532OXf interfaceC50532OXf;
        Object obj3;
        Object obj4;
        List listA0y;
        InterfaceC44707L2p interfaceC44707L2p;
        HT9 ht9 = (HT9) obj2;
        if (C43306Kco.A02(3, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(ht9, interfaceC09350Kg, 3);
            }
        }
        Object obj5 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(obj5);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) ht9.A00;
            JGU jgu = (JGU) obj;
            if (jgu instanceof C25860CHg) {
                C25860CHg c25860CHg = (C25860CHg) jgu;
                if (c25860CHg != null && (interfaceC50532OXf = (InterfaceC50532OXf) c25860CHg.A00) != null && (obj3 = (InterfaceC44706L2o) interfaceC50532OXf.BAr()) != null && (obj4 = (InterfaceC44705L2n) ((HT4) obj3).A0L(1335189101, C38173IAk.class, 257629624)) != null) {
                    ImmutableList immutableListA0c = ((HT4) obj4).A0c(-1525319953, C38172IAj.class, -1518405733);
                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                    Iterator it = immutableListA0c.iterator();
                    while (it.hasNext()) {
                        Object obj6 = (InterfaceC44711L2t) AbstractC165607oQ.A0H((HT4) ((InterfaceC44704L2m) it.next()), C38179IAq.class, 595798640, -1827072316);
                        C24750yX.A0G(obj6, 0);
                        HT4 ht4 = (HT4) obj6;
                        Object obj7 = (InterfaceC44710L2s) ht4.A0L(-309210225, C38178IAp.class, -413951989);
                        if (obj7 != null) {
                            ImmutableList immutableListA0b = ((HT4) obj7).A0b(311201063, C38177IAo.class);
                            listA0y = AbstractC22356AkH.A0y(immutableListA0b);
                            Iterator it2 = immutableListA0b.iterator();
                            while (it2.hasNext()) {
                                Object obj8 = (InterfaceC44708L2q) ((HT4) ((InterfaceC44709L2r) it2.next())).A0T(C38176IAn.class, 1207215962);
                                if (obj8 != null && (interfaceC44707L2p = (InterfaceC44707L2p) AbstractC165607oQ.A0H((HT4) obj8, C38175IAm.class, -999843202, -1159895265)) != null) {
                                    listA0y.add(AbstractC42037JuK.A03(interfaceC44707L2p));
                                }
                            }
                        } else {
                            listA0y = C17700kr.A00;
                        }
                        EnumC39904Iwn enumC39904IwnA00 = JH8.A00(ht4.A0m());
                        String strA0m = ht4.A0m();
                        if (strA0m == null) {
                            strA0m = "";
                        }
                        String strA0l = ht4.A0l();
                        if (strA0l == null) {
                            strA0l = "";
                        }
                        arrayListA0y.add(new C40955JZk(AbstractC41137Jcm.A01(AbstractC36437HSs.A14(ht4, EnumC39993IyI.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1109722326)), enumC39904IwnA00, null, strA0m, strA0l, ht4.A0n(), listA0y, ht4.getIntValue(-1957892357)));
                    }
                    if (!arrayListA0y.isEmpty()) {
                        ?? c42846KNr = new C42846KNr();
                        c42846KNr.A00 = arrayListA0y;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c42848KNt = c42846KNr;
                    }
                    if (C43306Kco.A00(c42848KNt, c43306KcoA01, interfaceC17470kT, 1) == c0ay) {
                        return c0ay;
                    }
                }
            } else if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            c42848KNt = C42848KNt.A00;
            if (C43306Kco.A00(c42848KNt, c43306KcoA01, interfaceC17470kT, 1) == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj5);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00dc A[PHI: r3
      0x00dc: PHI (r3v4 java.util.List) = (r3v3 java.util.List), (r3v6 java.util.List) binds: [B:101:0x00d0, B:126:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ff A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0089 A[EDGE_INSN: B:122:0x0089->B:91:0x0089 BREAK  A[LOOP:0: B:85:0x0062->B:123:0x0062], PHI: r3 r10
      0x0089: PHI (r3v6 java.util.List) = (r3v3 java.util.List), (r3v12 java.util.List) binds: [B:101:0x00d0, B:122:0x0089] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r10v4 com.google.common.collect.ImmutableList) = (r10v3 com.google.common.collect.ImmutableList), (r10v6 com.google.common.collect.ImmutableList) binds: [B:101:0x00d0, B:122:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.KNs, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0O(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        C42848KNt c42848KNt;
        ?? A1R;
        Object obj3;
        HT9 ht9 = (HT9) obj2;
        if (C43306Kco.A02(4, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(ht9, interfaceC09350Kg, 4);
            }
        }
        Object obj4 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(obj4);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) ht9.A00;
            JGU jgu = (JGU) obj;
            if (jgu instanceof C25860CHg) {
                Object obj5 = (InterfaceC44728L3k) JGU.A01(jgu);
                ImmutableList immutableListA0x = null;
                if (obj5 == null || (obj3 = (InterfaceC44727L3j) ((HT4) obj5).A0L(-631292529, C38202IBn.class, -935093243)) == null) {
                    List listA0A = C17700kr.A00;
                    if (immutableListA0x == null) {
                        Iterator it = immutableListA0x.iterator();
                        while (it.hasNext()) {
                            Object obj6 = (InterfaceC44725L3h) ((HT4) ((InterfaceC44726L3i) it.next())).A0W(C38200IBl.class, 1076942640, -606779209, 808513136);
                            if (obj6 != null) {
                                ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x((HT4) obj6, C38199IBk.class, 111433583, 1598604382);
                                A1R = AnonymousClass177.A1R(immutableListA0x2);
                                Iterator it2 = immutableListA0x2.iterator();
                                while (it2.hasNext()) {
                                    AbstractC42037JuK.A0D(A1R, it2);
                                }
                                C24750yX.A0G(A1R, 1);
                                J90 j90 = new J90();
                                j90.A00 = A1R;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (listA0A.isEmpty() || !A1R.isEmpty()) {
                                    ?? c42847KNs = new C42847KNs();
                                    c42847KNs.A01 = listA0A;
                                    c42847KNs.A00 = j90;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c42848KNt = c42847KNs;
                                }
                                if (C43306Kco.A00(c42848KNt, c43306KcoA01, interfaceC17470kT, 1) == c0ay) {
                                    return c0ay;
                                }
                            }
                        }
                        A1R = C17700kr.A00;
                        C24750yX.A0G(A1R, 1);
                        J90 j902 = new J90();
                        j902.A00 = A1R;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (listA0A.isEmpty()) {
                        }
                        ?? c42847KNs2 = new C42847KNs();
                        c42847KNs2.A01 = listA0A;
                        c42847KNs2.A00 = j902;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c42848KNt = c42847KNs2;
                        if (C43306Kco.A00(c42848KNt, c43306KcoA01, interfaceC17470kT, 1) == c0ay) {
                        }
                    } else {
                        A1R = C17700kr.A00;
                        C24750yX.A0G(A1R, 1);
                        J90 j9022 = new J90();
                        j9022.A00 = A1R;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (listA0A.isEmpty()) {
                        }
                        ?? c42847KNs22 = new C42847KNs();
                        c42847KNs22.A01 = listA0A;
                        c42847KNs22.A00 = j9022;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c42848KNt = c42847KNs22;
                        if (C43306Kco.A00(c42848KNt, c43306KcoA01, interfaceC17470kT, 1) == c0ay) {
                        }
                    }
                } else {
                    immutableListA0x = AbstractC165607oQ.A0x((HT4) obj3, C38201IBm.class, 111433583, 1935546615);
                    Iterator it3 = immutableListA0x.iterator();
                    while (it3.hasNext()) {
                        InterfaceC44721L3d interfaceC44721L3d = (InterfaceC44721L3d) ((HT4) ((InterfaceC44726L3i) it3.next())).A0W(C38196IBh.class, 374350253, -433490554, -792907871);
                        if (interfaceC44721L3d != null && (listA0A = AbstractC42037JuK.A0A(interfaceC44721L3d)) != null) {
                            break;
                        }
                    }
                    List listA0A2 = C17700kr.A00;
                    if (immutableListA0x == null) {
                    }
                }
            } else if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            c42848KNt = C42848KNt.A00;
            if (C43306Kco.A00(c42848KNt, c43306KcoA01, interfaceC17470kT, 1) == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj4);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0P(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        C39475Ipe c39475Ipe;
        HT9 ht9 = (HT9) obj;
        if (C43307Kcp.A01(39, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(ht9, interfaceC09350Kg, 39);
            }
        }
        Object obj3 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(obj3);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) ht9.A00;
            JGU jgu = (JGU) obj2;
            if (jgu instanceof C25860CHg) {
                List list = (List) ((C25860CHg) jgu).A00;
                C24750yX.A0G(list, 1);
                C39476Ipf c39476Ipf = new C39476Ipf();
                c39476Ipf.A00 = list;
                c39475Ipe = c39476Ipf;
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                ImagineError imagineError = (ImagineError) ((C39433Iox) jgu).A00;
                C24750yX.A0G(imagineError, 1);
                C39475Ipe c39475Ipe2 = new C39475Ipe();
                c39475Ipe2.A00 = imagineError;
                c39475Ipe = c39475Ipe2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c43307Kcp.A00 = 1;
            if (interfaceC17470kT.emit(c39475Ipe, c43307Kcp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    public static Object A0Q(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        Object value;
        JZF jzf;
        C42811KMi c42811KMi;
        Object value2;
        JAG jag;
        Object value3;
        Object c39512IqF;
        Object value4;
        Object c39510IqD;
        C39510IqD c39510IqD2;
        View view;
        Context context;
        View view2;
        Context context2;
        switch (i) {
            case 31:
                C41743Jmo c41743Jmo = (C41743Jmo) obj2;
                C39570IrK c39570IrK = (C39570IrK) ((HT9) obj).A00;
                if (c41743Jmo != null && (view2 = c39570IrK.mView) != null && (context2 = view2.getContext()) != null) {
                    String strA0t = c41743Jmo.A00;
                    if (strA0t == null) {
                        strA0t = C18N.A0t(context2, 2132026513);
                    }
                    String string = context2.getString(2132026495);
                    if (c41743Jmo.A01 == null) {
                        string = null;
                    }
                    C39570IrK.A02(c39570IrK, new C29717DxA(c41743Jmo, string, strA0t, 5));
                    break;
                }
                break;
            case 32:
                C41741Jmm c41741Jmm = (C41741Jmm) obj2;
                C39644IsY c39644IsY = (C39644IsY) ((HT9) obj).A00;
                if (c41741Jmm != null && (view = c39644IsY.mView) != null && (context = view.getContext()) != null) {
                    String strA0t2 = c41741Jmm.A00;
                    if (strA0t2 == null) {
                        strA0t2 = C18N.A0t(context, 2132026513);
                    }
                    String string2 = context.getString(2132026495);
                    if (c41741Jmm.A01 == null) {
                        string2 = null;
                    }
                    C39644IsY.A02(c39644IsY, new C29717DxA(c41741Jmm, string2, strA0t2, 6));
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return A07(obj2, obj);
            case 34:
                return A08(obj2, obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((C37455Hqz) ((HT9) obj).A00).A0B = (AbstractC40253J6q) obj2;
                break;
            case 36:
                ((C37455Hqz) ((HT9) obj).A00).A0C = (AbstractC40110J0z) obj2;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                InterfaceC44182KsQ interfaceC44182KsQ = (InterfaceC44182KsQ) obj2;
                C37455Hqz c37455Hqz = (C37455Hqz) ((HT9) obj).A00;
                if (c37455Hqz.A0B instanceof C39508IqB) {
                    C24750yX.A0G(interfaceC44182KsQ, 0);
                    C37455Hqz.A04(c37455Hqz, new C39508IqB(interfaceC44182KsQ), false);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A06(obj2, obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                J9P j9p = (J9P) obj2;
                C0WC c0wc = ((C37455Hqz) ((HT9) obj).A00).A0U;
                do {
                    value4 = c0wc.getValue();
                    c39510IqD = (AbstractC40253J6q) value4;
                    if ((c39510IqD instanceof C39510IqD) && (c39510IqD2 = (C39510IqD) c39510IqD) != null) {
                        List list = j9p.A01;
                        String str = c39510IqD2.A01;
                        String str2 = c39510IqD2.A00;
                        boolean z = c39510IqD2.A03;
                        C24750yX.A0I(str, str2);
                        c39510IqD = new C39510IqD(str, str2, list, z);
                    }
                } while (!c0wc.AH4(value4, c39510IqD));
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                HT9 ht9 = (HT9) obj;
                C40318J9n c40318J9n = (C40318J9n) obj2;
                if (c40318J9n != null) {
                    C37455Hqz c37455Hqz2 = (C37455Hqz) ht9.A00;
                    if (C42031JuB.A05(c37455Hqz2.A03)) {
                        C0WC c0wc2 = c37455Hqz2.A0U;
                        do {
                            value3 = c0wc2.getValue();
                            c39512IqF = value3;
                            if ((value3 instanceof C39512IqF) && C42031JuB.A06(c37455Hqz2.A03)) {
                                C42811KMi c42811KMi2 = new C42811KMi();
                                c42811KMi2.A00 = c40318J9n;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c39512IqF = new C39512IqF(c42811KMi2, c37455Hqz2.A0J);
                            }
                        } while (!c0wc2.AH4(value3, c39512IqF));
                    }
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                boolean zA1U = AnonymousClass001.A1U(obj2);
                C37455Hqz c37455Hqz3 = (C37455Hqz) ((HT9) obj).A00;
                AbstractC40253J6q abstractC40253J6q = c37455Hqz3.A0B;
                if (C42031JuB.A05(c37455Hqz3.A03) && c37455Hqz3.A0E != ImagineFeature.A07) {
                    if ((!(abstractC40253J6q instanceof C39508IqB) || !zA1U) && (!(abstractC40253J6q instanceof C39510IqD) || !zA1U)) {
                        if ((abstractC40253J6q instanceof C39512IqF) && !zA1U) {
                            c37455Hqz3.A0G();
                            break;
                        }
                    } else {
                        C37455Hqz.A04(c37455Hqz3, new C39512IqF(C42812KMj.A00, null), false);
                        break;
                    }
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                HT9 ht92 = (HT9) obj;
                if (obj2 instanceof ImagineError.NoMEmuProfile) {
                    Function1 function1 = ((C37454Hqy) ht92.A00).A0A;
                    C39527IqU c39527IqU = new C39527IqU();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(c39527IqU);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                InterfaceC44182KsQ interfaceC44182KsQ2 = (InterfaceC44182KsQ) obj2;
                C0WC c0wc3 = ((C37449Hqq) ((HT9) obj).A00).A0E;
                do {
                    value2 = c0wc3.getValue();
                    JAG jag2 = (JAG) value2;
                    ImageAspectRatio imageAspectRatio = jag2.A00;
                    String str3 = jag2.A02;
                    boolean z2 = jag2.A03;
                    AbstractC93764aE.A13(interfaceC44182KsQ2, imageAspectRatio, str3);
                    jag = new JAG();
                    jag.A01 = interfaceC44182KsQ2;
                    jag.A00 = imageAspectRatio;
                    jag.A02 = str3;
                    jag.A03 = z2;
                } while (!AbstractC36436HSr.A1Z(value2, jag, c0wc3));
            case 44:
                C40318J9n c40318J9n2 = (C40318J9n) obj2;
                C37456Hr1 c37456Hr1 = (C37456Hr1) ((HT9) obj).A00;
                C0WC c0wc4 = c37456Hr1.A0A;
                do {
                    value = c0wc4.getValue();
                    jzf = (JZF) value;
                    if (c40318J9n2 == null) {
                        break;
                    } else {
                        c42811KMi = new C42811KMi();
                        c42811KMi.A00 = c40318J9n2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } while (!c0wc4.AH4(value, JZF.A00(c42811KMi, c37456Hr1.A07, jzf.A02, jzf.A03)));
            case 45:
                return A04(obj2, obj);
            case 46:
                return A05(obj2, obj);
            default:
                return A0R(obj2, obj, interfaceC09350Kg, i);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:163:0x0120. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0R(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) throws JSONException {
        InterfaceC44177KsL interfaceC44177KsL;
        C40816JTr c40816JTr;
        C42023Ju0 c42023Ju0A00;
        C41775JnL c41775JnLA00;
        EnumC39835Ivg enumC39835Ivg;
        C40202J4q c40202J4q;
        String string;
        String string2;
        C40929JYj c40929JYj;
        C40929JYj c40929JYj2;
        String strA0t;
        int i2;
        String string3;
        String string4;
        String strA0t2;
        DialogInterface.OnClickListener onClickListenerA00;
        DialogInterface.OnClickListener onClickListenerA002;
        Object value;
        View view;
        Context context;
        View view2;
        Context context2;
        switch (i) {
            case 47:
                C41743Jmo c41743Jmo = (C41743Jmo) obj;
                C39571IrL c39571IrL = (C39571IrL) ((HT9) obj2).A00;
                if (c41743Jmo != null && (view2 = c39571IrL.mView) != null && (context2 = view2.getContext()) != null) {
                    String strA0t3 = c41743Jmo.A00;
                    if (strA0t3 == null) {
                        strA0t3 = C18N.A0t(context2, 2132026513);
                    }
                    String string5 = context2.getString(2132026495);
                    if (c41743Jmo.A01 == null) {
                        string5 = null;
                    }
                    C39571IrL.A03(c39571IrL, new C29717DxA(c41743Jmo, string5, strA0t3, 7));
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C41743Jmo c41743Jmo2 = (C41743Jmo) obj;
                C39647Isb c39647Isb = (C39647Isb) ((HT9) obj2).A00;
                if (c41743Jmo2 != null && (view = c39647Isb.mView) != null && (context = view.getContext()) != null) {
                    String strA0t4 = c41743Jmo2.A00;
                    if (strA0t4 == null) {
                        strA0t4 = C18N.A0t(context, 2132026513);
                    }
                    String string6 = context.getString(2132026495);
                    if (c41743Jmo2.A01 == null) {
                        string6 = null;
                    }
                    C39647Isb.A03(c39647Isb, new C29717DxA(c41743Jmo2, string6, strA0t4, 8));
                }
                return C0Es.A00;
            case 49:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C39647Isb c39647Isb2 = (C39647Isb) ((HT9) obj2).A00;
                c39647Isb2.A0G(C42023Ju0.A00(null, null, AbstractC36435HSq.A1E(c39647Isb2.A0A), null, null, AbstractC22353AkE.A0v(c39647Isb2.requireContext(), zA1U ? 2132026420 : 2132026500), null, 16777198, 0L, false, !zA1U, false, false));
                return C0Es.A00;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 51:
                ((C2JG) ((HT9) obj2).A00).A04(obj);
                return C0Es.A00;
            case 52:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C37453Hqx c37453Hqx = (C37453Hqx) ((HT9) obj2).A00;
                c37453Hqx.A0N = zA1U2;
                C0WC c0wc = c37453Hqx.A0J;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, C41995JtQ.A01(null, null, (C41995JtQ) value, null, null, null, null, null, null, null, 0.0f, 4194295, zA1U2 ? true : c37453Hqx.A04.A0J, false, false, false, false, false, false)));
                return C0Es.A00;
            case 53:
                return A01(obj, obj2);
            case 54:
                enumC39835Ivg = (EnumC39835Ivg) obj;
                c40202J4q = (C40202J4q) ((C39643IsX) ((HT9) obj2).A00).A08.getValue();
                switch (AbstractC22359AkK.A03(enumC39835Ivg)) {
                    case 1:
                        Context context3 = c40202J4q.A00;
                        string = context3.getString(2132025559);
                        string2 = context3.getString(2132025558);
                        String strA0t5 = C18N.A0t(context3, 2132025557);
                        DialogInterfaceOnClickListenerC42096JvP dialogInterfaceOnClickListenerC42096JvPA00 = DialogInterfaceOnClickListenerC42096JvP.A00(c40202J4q, 49);
                        Integer num = C0RG.A00;
                        c40929JYj = new C40929JYj(dialogInterfaceOnClickListenerC42096JvPA00, strA0t5, num);
                        c40929JYj2 = new C40929JYj(DialogInterfaceOnClickListenerC42092JvL.A00, C18N.A0t(context3, 2132025556), num);
                        DialogInterfaceC37358Hog dialogInterfaceC37358HogA00 = AbstractC41191Jdf.A00(c40202J4q.A00, c40929JYj, c40929JYj2, string, string2);
                        dialogInterfaceC37358HogA00.setOnDismissListener(new DialogInterfaceOnDismissListenerC42103JvW(c40202J4q, 11));
                        dialogInterfaceC37358HogA00.setCancelable(false);
                        dialogInterfaceC37358HogA00.show();
                        break;
                    case 2:
                        Context context4 = c40202J4q.A00;
                        string = context4.getString(2132025583);
                        string2 = context4.getString(2132025582);
                        strA0t = C18N.A0t(context4, 2132025581);
                        i2 = 48;
                        onClickListenerA002 = DialogInterfaceOnClickListenerC42096JvP.A00(c40202J4q, i2);
                        c40929JYj = null;
                        c40929JYj2 = new C40929JYj(onClickListenerA002, strA0t, C0RG.A00);
                        DialogInterfaceC37358Hog dialogInterfaceC37358HogA002 = AbstractC41191Jdf.A00(c40202J4q.A00, c40929JYj, c40929JYj2, string, string2);
                        dialogInterfaceC37358HogA002.setOnDismissListener(new DialogInterfaceOnDismissListenerC42103JvW(c40202J4q, 11));
                        dialogInterfaceC37358HogA002.setCancelable(false);
                        dialogInterfaceC37358HogA002.show();
                        break;
                    case 3:
                        Context context5 = c40202J4q.A00;
                        string3 = context5.getString(2132025630);
                        string4 = context5.getString(2132025582);
                        strA0t2 = C18N.A0t(context5, 2132025556);
                        onClickListenerA00 = DialogInterfaceOnClickListenerC42096JvP.A00(c40202J4q, 51);
                        DialogInterfaceC37358Hog dialogInterfaceC37358HogA003 = AbstractC41191Jdf.A00(c40202J4q.A00, null, new C40929JYj(onClickListenerA00, strA0t2, C0RG.A00), string3, string4);
                        dialogInterfaceC37358HogA003.setOnDismissListener(new DialogInterfaceOnDismissListenerC42103JvW(c40202J4q, 11));
                        dialogInterfaceC37358HogA003.setCancelable(false);
                        dialogInterfaceC37358HogA003.show();
                        C41916Jrg.A02(EnumC40075Izp.A0E, c40202J4q.A01);
                        break;
                    case 4:
                        Context context6 = c40202J4q.A00;
                        string = context6.getString(2132025617);
                        string2 = context6.getString(2132025616);
                        strA0t = C18N.A0t(context6, 2132025615);
                        i2 = 50;
                        onClickListenerA002 = DialogInterfaceOnClickListenerC42096JvP.A00(c40202J4q, i2);
                        c40929JYj = null;
                        c40929JYj2 = new C40929JYj(onClickListenerA002, strA0t, C0RG.A00);
                        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0022 = AbstractC41191Jdf.A00(c40202J4q.A00, c40929JYj, c40929JYj2, string, string2);
                        dialogInterfaceC37358HogA0022.setOnDismissListener(new DialogInterfaceOnDismissListenerC42103JvW(c40202J4q, 11));
                        dialogInterfaceC37358HogA0022.setCancelable(false);
                        dialogInterfaceC37358HogA0022.show();
                        break;
                    case 5:
                        Context context7 = c40202J4q.A00;
                        string = context7.getString(2132025607);
                        string2 = context7.getString(2132025606);
                        strA0t = C18N.A0t(context7, 2132025581);
                        onClickListenerA002 = DialogInterfaceOnClickListenerC42094JvN.A00;
                        c40929JYj = null;
                        c40929JYj2 = new C40929JYj(onClickListenerA002, strA0t, C0RG.A00);
                        DialogInterfaceC37358Hog dialogInterfaceC37358HogA00222 = AbstractC41191Jdf.A00(c40202J4q.A00, c40929JYj, c40929JYj2, string, string2);
                        dialogInterfaceC37358HogA00222.setOnDismissListener(new DialogInterfaceOnDismissListenerC42103JvW(c40202J4q, 11));
                        dialogInterfaceC37358HogA00222.setCancelable(false);
                        dialogInterfaceC37358HogA00222.show();
                        break;
                    case 6:
                        Context context8 = c40202J4q.A00;
                        string3 = context8.getString(2132025630);
                        string4 = context8.getString(2132025582);
                        strA0t2 = C18N.A0t(context8, 2132025581);
                        onClickListenerA00 = DialogInterfaceOnClickListenerC42093JvM.A00;
                        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0032 = AbstractC41191Jdf.A00(c40202J4q.A00, null, new C40929JYj(onClickListenerA00, strA0t2, C0RG.A00), string3, string4);
                        dialogInterfaceC37358HogA0032.setOnDismissListener(new DialogInterfaceOnDismissListenerC42103JvW(c40202J4q, 11));
                        dialogInterfaceC37358HogA0032.setCancelable(false);
                        dialogInterfaceC37358HogA0032.show();
                        C41916Jrg.A02(EnumC40075Izp.A0E, c40202J4q.A01);
                        break;
                }
                return C0Es.A00;
            case 55:
                enumC39835Ivg = (EnumC39835Ivg) obj;
                c40202J4q = ((C39654Isi) ((HT9) obj2).A00).A02;
                switch (AbstractC22359AkK.A03(enumC39835Ivg)) {
                }
                return C0Es.A00;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return A02(obj, obj2);
            case 57:
                interfaceC44177KsL = (InterfaceC44177KsL) obj;
                c40816JTr = ((C39562Ir3) ((HT9) obj2).A00).A08;
                if (c40816JTr != null) {
                    C24750yX.A0O("bottomSheetConfigProvider");
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0G(interfaceC44177KsL, 0);
                if ((interfaceC44177KsL instanceof KNV) || (interfaceC44177KsL instanceof C42829KNa)) {
                    c42023Ju0A00 = C42023Ju0.A00(null, null, c40816JTr.A02, null, null, null, null, 16776959, 0L, false, false, true, false);
                } else if (interfaceC44177KsL instanceof KNW) {
                    if (c40816JTr.A01.A0F) {
                        c41775JnLA00 = null;
                    } else {
                        Integer num2 = C0RG.A01;
                        Context context9 = c40816JTr.A00;
                        c41775JnLA00 = C41775JnL.A00(null, context9.getString(2132025592), num2, C18N.A0t(context9, 2132025592), C36628Had.A00(c40816JTr, 38));
                    }
                    c42023Ju0A00 = C42023Ju0.A00(null, null, c40816JTr.A02, new C41778JnO(EnumC40032Iyw.A0k, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43986Kod.A00(c40816JTr, 1), 2132026531), null, null, c41775JnLA00 != null ? C24750yX.A07(c41775JnLA00) : C17700kr.A00, 16776767, 0L, false, false, true, false);
                } else {
                    c42023Ju0A00 = c40816JTr.A02;
                }
                while (!AbstractC22355AkG.A1a(c42023Ju0A00, c40816JTr.A04)) {
                }
                return C0Es.A00;
            case 58:
                return A03(obj, obj2);
            case 59:
                HT9 ht9 = (HT9) obj2;
                interfaceC44177KsL = (InterfaceC44177KsL) obj;
                if (interfaceC44177KsL instanceof KNV) {
                    c40816JTr = ((C39563Ir4) ht9.A00).A08;
                    if (c40816JTr != null) {
                    }
                }
                return C0Es.A00;
            case 60:
                return A0M(obj, obj2, interfaceC09350Kg);
            case 61:
                return A0N(obj, obj2, interfaceC09350Kg);
            case 62:
                return A0O(obj, obj2, interfaceC09350Kg);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00ac  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C42023Ju0 c42023Ju0A0J;
        C39648Isc c39648Isc;
        Object value;
        C41974Jss c41974Jss;
        Object value2;
        C40963JZs c40963JZs;
        boolean z;
        CharSequence charSequence;
        Object value3;
        C41759Jn4 c41759Jn4;
        int i = this.f2103$t;
        switch (i) {
            case 0:
                return A0K(this, obj);
            case 1:
                ((C51092Nv) this.A00).A01.A03(obj);
                return C0Es.A00;
            case 2:
                BTN btn = (BTN) obj;
                ((K5X) this.A00).CWi(btn.A01 ? TriState.YES : TriState.NO, (List) btn.A00);
                return C0Es.A00;
            case 3:
                Object obj2 = ((MailboxNullable) obj).value;
                if (obj2 != null) {
                    ((AnonymousClass794) this.A00).A09(obj2);
                }
                return C0Es.A00;
            case 4:
                return A0D(this, obj);
            case 5:
                String string = obj.toString();
                Context context = (Context) this.A00;
                C18P.A1K(string, context);
                C41015Jam.A00(context);
                return C0Es.A00;
            case 6:
                return A0A(this, obj);
            case 7:
                C39648Isc c39648Isc2 = (C39648Isc) this.A00;
                c42023Ju0A0J = c39648Isc2.A0J(c39648Isc2.requireContext(), (JZD) obj);
                c39648Isc = c39648Isc2;
                c39648Isc.A0G(c42023Ju0A0J);
                return C0Es.A00;
            case 8:
                C41771JnH c41771JnH = (C41771JnH) obj;
                AbstractC40100J0p abstractC40100J0p = c41771JnH.A02;
                if (abstractC40100J0p != null) {
                    C37464HrD.A03(abstractC40100J0p, (C37464HrD) this.A00);
                }
                if (c41771JnH.A00 != null || c41771JnH.A04 != null) {
                    C37464HrD.A02(c41771JnH, (C37464HrD) this.A00, true);
                }
                return C0Es.A00;
            case 9:
                C39649Isd c39649Isd = (C39649Isd) this.A00;
                c42023Ju0A0J = C39649Isd.A02(c39649Isd);
                c39648Isc = c39649Isd;
                c39648Isc.A0G(c42023Ju0A0J);
                return C0Es.A00;
            case 10:
                if (obj == EnumC39727Itw.A02) {
                    ((AbstractC39424Ioo) this.A00).A0H(null);
                }
                return C0Es.A00;
            case 11:
                return A0J(this, obj);
            case 12:
                C41974Jss c41974Jss2 = (C41974Jss) obj;
                InterfaceC60216UDy interfaceC60216UDy = c41974Jss2.A06;
                if (!interfaceC60216UDy.isEmpty()) {
                    C0WC c0wc = ((C42021Jtx) this.A00).A01;
                    do {
                        value = c0wc.getValue();
                        c41974Jss = (C41974Jss) value;
                        if (c41974Jss == null) {
                            c41974Jss = new C41974Jss(EnumC39956Ixd.A04, "featured_characters");
                        }
                    } while (!c0wc.AH4(value, C41974Jss.A00(c41974Jss2.A00, c41974Jss2.A01, c41974Jss.A02, c41974Jss.A04, c41974Jss.A03, C42021Jtx.A05(c41974Jss.A06, interfaceC60216UDy), c41974Jss.A05)));
                }
                return C0Es.A00;
            case 13:
                C42021Jtx c42021Jtx = (C42021Jtx) this.A00;
                C42021Jtx.A07(c42021Jtx, "YOUR_AIS", C36646Hav.A00(c42021Jtx, obj, 18));
                return C0Es.A00;
            case 14:
                return A0H(this, obj);
            case 15:
                return A09(this, obj);
            case 16:
                C41772JnI c41772JnI = (C41772JnI) obj;
                JSL jsl = ((C37448Hqp) this.A00).A03;
                C24750yX.A0G(c41772JnI, 0);
                jsl.A00 = c41772JnI;
                return C0Es.A00;
            case 17:
                return A0F(this, obj);
            case 18:
                ViewModel viewModel = (ViewModel) this.A00;
                AbstractC42681u7.A02(null, null, new C22550AnU(viewModel, (String) obj, null, 49), ViewModelKt.getViewModelScope(viewModel), 3);
                return C0Es.A00;
            case 19:
                if (C43307Kcp.A01(37, interfaceC09350Kg)) {
                    C43307Kcp c43307Kcp = (C43307Kcp) interfaceC09350Kg;
                    int i2 = c43307Kcp.A00;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp.A00 = i2 - Integer.MIN_VALUE;
                    } else {
                        c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 37);
                    }
                    Object obj3 = c43307Kcp.A02;
                    C0AY c0ay = C0AY.A02;
                    int i3 = c43307Kcp.A00;
                    if (i3 == 0) {
                        C0AX.A01(obj3);
                        InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
                        String str = ((C41777JnN) obj).A04;
                        c43307Kcp.A00 = 1;
                        if (interfaceC17470kT.emit(str, c43307Kcp) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i3 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    }
                }
                return C0Es.A00;
            case 20:
                C41777JnN c41777JnN = (C41777JnN) obj;
                JSL jsl2 = ((C37461Hr6) this.A00).A02;
                C24750yX.A0G(c41777JnN, 0);
                jsl2.A01 = c41777JnN;
                return C0Es.A00;
            case 21:
                return A0C(this, obj);
            case 22:
                return A0P(this, obj, interfaceC09350Kg);
            case 23:
            case 24:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C0WC c0wc2 = ((CanvasCreationViewModel) this.A00).A0J;
                do {
                    value2 = c0wc2.getValue();
                    c40963JZs = (C40963JZs) value2;
                    z = zA1U || (c40963JZs.A03.length() == 0 && c40963JZs.A00 == null);
                    charSequence = c40963JZs.A03;
                } while (!c0wc2.AH4(value2, C40963JZs.A00(c40963JZs.A00, c40963JZs.A01, c40963JZs.A02, charSequence, c40963JZs.A04, c40963JZs.A05, c40963JZs.A06, zA1U, z, c40963JZs.A07, c40963JZs.A0B, z)));
                return C0Es.A00;
            case 25:
                return A0L(this, obj);
            case 26:
                return A0G(this, obj);
            case 27:
                return A0B(this, obj);
            case 28:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C0WC c0wc3 = ((InspirationViewModel) this.A00).A0C;
                do {
                    value3 = c0wc3.getValue();
                    c41759Jn4 = (C41759Jn4) value3;
                } while (!c0wc3.AH4(value3, C41759Jn4.A00(c41759Jn4.A00, c41759Jn4.A01, zA1U2, c41759Jn4.A02, c41759Jn4.A03)));
                return C0Es.A00;
            case 29:
                return A0E(this, obj);
            case 30:
                return A0I(this, obj);
            default:
                return A0Q(this, obj, interfaceC09350Kg, i);
        }
    }
}
