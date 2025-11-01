package p000X;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.advancedcryptotransport.backgroundsync.daemon.BackgroundSyncDaemon;
import com.facebook.analytics2.healthcounter.HCLogDataStruct;
import com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.falco.fabric.FFSingletonJNILogger;
import com.facebook.graphservice.interfaces.Summary;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.io.File;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L9C extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2661$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L9C(Object obj, int i) {
        super(1);
        this.f2661$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, L9C l9c) {
        C24750yX.A0G(obj, 0);
        return l9c.A00;
    }

    private final void A01(C2H4 c2h4) {
        C46138Lrs c46138Lrs = (C46138Lrs) A00(c2h4, this);
        NG9 ng9 = c46138Lrs.A01;
        List list = c46138Lrs.A02;
        MutableLiveData mutableLiveData = c46138Lrs.A00;
        C18Q.A0W(ng9, list, mutableLiveData);
        ILI ili = new ILI();
        ili.A01 = ng9;
        ili.A02 = list;
        ili.A00 = mutableLiveData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4.A00(ili);
        c2h4.A00(new C24874Bmp(ng9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:379:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0288  */
    /* JADX WARN: Type inference failed for: r0v70, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v20, types: [X.MHK[]] */
    /* JADX WARN: Type inference failed for: r4v25, types: [X.MHK] */
    /* JADX WARN: Type inference failed for: r4v26, types: [X.MHK] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.0kr] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
        ContactValuesModel contactValuesModel;
        ?? A1R;
        ?? A1R2;
        long j;
        BrowserExtensionsAutofillData browserExtensionsAutofillData;
        C36443HSz c36443HSz;
        float scaleX;
        C36884Het c39365Inm;
        List listA02;
        HT4 ht4;
        HT4 ht42;
        HT4 ht43;
        HT4 ht44;
        HT4 ht45;
        HT4 ht46;
        ArrayList arrayList;
        HT4 ht47;
        ImmutableList immutableListA0c;
        Summary summary;
        int readHoldCount;
        C22I c22i;
        ?? r4;
        Exception exc;
        Object c93844aN;
        switch (this.f2661$t) {
            case 0:
            case 1:
            case 2:
                c36443HSz = (C36443HSz) obj;
                scaleX = ((View) A00(c36443HSz, this)).getRotation();
                c36443HSz.A04(AbstractC36841HeB.A00(scaleX), 3);
                return c36443HSz;
            case 3:
            case 4:
            case 5:
                c36443HSz = (C36443HSz) obj;
                scaleX = ((View) A00(c36443HSz, this)).getScaleX();
                c36443HSz.A04(AbstractC36841HeB.A00(scaleX), 3);
                return c36443HSz;
            case 6:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C38584IRa c38584IRa = (C38584IRa) A00(c49412Fr, this);
                c49412Fr.A02(new HTW(c38584IRa, 10), new Object[]{c38584IRa.A02.A03()});
                return C0Es.A00;
            case 7:
                C118825ig c118825ig = (C118825ig) obj;
                C24750yX.A0G(c118825ig, 0);
                Object objA01 = AbstractC36766Hcw.A01(HYL.A04(c118825ig).A06, c118825ig, AbstractC44812L6r.A0w(c118825ig), (InterfaceC44543KyP) this.A00);
                if (!(objA01 instanceof Boolean)) {
                    objA01 = null;
                }
                return Boolean.valueOf(AbstractC22359AkK.A1Y(objA01));
            case 8:
                LDR ldr = (LDR) obj;
                C24750yX.A0G(ldr, 0);
                LDJ ldj = (LDJ) this.A00;
                List listA0B = ldj.A03.A0U.A0B();
                C24750yX.A0C(listA0B);
                if (C24750yX.areEqual(AbstractC12100Xa.A0X(listA0B), ldj.A02)) {
                    LDJ.A00(ldj, ldr);
                }
                return C0Es.A00;
            case 9:
            case 12:
            case 14:
                Animator.AnimatorListener animatorListener = (Animator.AnimatorListener) obj;
                C24750yX.A0G(animatorListener, 0);
                animatorListener.onAnimationEnd((Animator) this.A00);
                return C0Es.A00;
            case 10:
            case 13:
                Animator.AnimatorListener animatorListener2 = (Animator.AnimatorListener) obj;
                animatorListener2.onAnimationCancel((Animator) A00(animatorListener2, this));
                return C0Es.A00;
            case 11:
            case 15:
                Animator.AnimatorListener animatorListener3 = (Animator.AnimatorListener) obj;
                C24750yX.A0G(animatorListener3, 0);
                animatorListener3.onAnimationStart((Animator) this.A00);
                return C0Es.A00;
            case 16:
                C36853HeO c36853HeO = (C36853HeO) obj;
                C24750yX.A0G(c36853HeO, 0);
                return Boolean.valueOf(((List) this.A00).contains(c36853HeO.A04));
            case 17:
            case 23:
                r4 = obj;
                c22i = (C22I) this.A00;
                c93844aN = new C93844aN(r4);
                c22i.A05(c93844aN);
                return C0Es.A00;
            case 18:
            case 21:
            case 22:
            case 24:
            default:
                String strA0v = AbstractC22356AkH.A0v(obj);
                c22i = (C22I) this.A00;
                exc = new Exception(strA0v);
                c93844aN = new C23227AzL(exc);
                c22i.A05(c93844aN);
                return C0Es.A00;
            case 19:
                exc = (Exception) obj;
                c22i = (C22I) A00(exc, this);
                c93844aN = new C23227AzL(exc);
                c22i.A05(c93844aN);
                return C0Es.A00;
            case 20:
                c22i = (C22I) A00(obj, this);
                ?? Values = MHK.values();
                int length = Values.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        r4 = Values[i];
                        if (!C24750yX.areEqual(r4.value, obj)) {
                            i++;
                        }
                    } else {
                        r4 = MHK.A04;
                    }
                }
                c93844aN = new C93844aN(r4);
                c22i.A05(c93844aN);
                return C0Es.A00;
            case 25:
                BackgroundSyncDaemon.setForegroundUserId((String) obj);
                return C0Es.A00;
            case 26:
                String str = (String) obj;
                JSONObject jSONObject = (JSONObject) this.A00;
                AbstractC44810L6p.A1J(str);
                return Boolean.valueOf(jSONObject.get(str) instanceof String);
            case 27:
                String str2 = (String) obj;
                C24750yX.A0K(str2, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = ((JSONObject) this.A00).get(str2);
                C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
                return C18N.A17(str2, obj2);
            case 28:
                C24750yX.A0G(obj, 0);
                C06E c06e = (C06E) obj;
                InterfaceC93304Yq interfaceC93304Yq = C77273iM.A04;
                if (interfaceC93304Yq == null) {
                    C24750yX.A0O("writeLatch");
                    throw C0RU.createAndThrow();
                }
                interfaceC93304Yq.DLE();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                while (!c06e.isEmpty()) {
                    arrayListA0t.add(c06e.removeFirst());
                }
                FFSingletonJNILogger.bumpHealthCountersBatch((HCLogDataStruct[]) arrayListA0t.toArray(new HCLogDataStruct[0]));
                return C0Es.A00;
            case 29:
                List list = (List) obj;
                ?? A0t = AnonymousClass001.A0t();
                if (list != null) {
                    Set set = (Set) this.A00;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Iterator itA10 = AbstractC22353AkE.A10(it.next());
                        while (itA10.hasNext()) {
                            BrowserExtensionsAutofillData browserExtensionsAutofillDataA02 = ((BrowserExtensionsAutofillData) itA10.next()).A02(set);
                            C24750yX.A0K(browserExtensionsAutofillDataA02, "null cannot be cast to non-null type T of com.facebook.android.instantexperiences.autofill.model.AutofillDataProvider.Companion.addDataToResultsWithWhitelistedFields");
                            Map map = browserExtensionsAutofillDataA02.A00;
                            if (!map.isEmpty()) {
                                Iterator itA12 = AnonymousClass001.A12(map);
                                while (true) {
                                    if (!itA12.hasNext()) {
                                        break;
                                    }
                                    String str3 = (String) C18P.A0g(itA12);
                                    if (str3 != null && str3.length() != 0) {
                                        Iterator it2 = A0t.iterator();
                                        do {
                                            if (it2.hasNext()) {
                                                browserExtensionsAutofillData = (BrowserExtensionsAutofillData) it2.next();
                                                if (browserExtensionsAutofillData.A06(browserExtensionsAutofillDataA02)) {
                                                    A0t.remove(browserExtensionsAutofillData);
                                                }
                                            }
                                            A0t.add(browserExtensionsAutofillDataA02);
                                        } while (!browserExtensionsAutofillDataA02.A06(browserExtensionsAutofillData));
                                    }
                                }
                            }
                        }
                    }
                }
                return A0t;
            case 30:
                ImmutableList immutableList = (ImmutableList) obj;
                C170227xF c170227xF = (C170227xF) this.A00;
                ReentrantReadWriteLock reentrantReadWriteLock = c170227xF.A01;
                ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                    readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                    for (int i2 = 0; i2 < readHoldCount; i2++) {
                        lock.unlock();
                    }
                } else {
                    readHoldCount = 0;
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    if (immutableList != null) {
                        c170227xF.A03 = immutableList;
                        c170227xF.A04 = C0RG.A0C;
                    } else {
                        c170227xF.A04 = C0RG.A0N;
                    }
                    CopyOnWriteArraySet copyOnWriteArraySet = c170227xF.A00;
                    List listA0m = AbstractC12100Xa.A0m(copyOnWriteArraySet);
                    copyOnWriteArraySet.clear();
                    int i3 = 0;
                    boolean z = immutableList != null;
                    Iterator it3 = listA0m.iterator();
                    while (it3.hasNext()) {
                        Function1 function1 = (Function1) ((Reference) it3.next()).get();
                        if (function1 != null) {
                            AbstractC165617oR.A1Z(function1, z);
                        }
                    }
                    return C0Es.A00;
                } finally {
                    for (int i4 = 0; i4 < readHoldCount; i4++) {
                        lock.lock();
                    }
                    writeLock.unlock();
                }
            case 31:
                C49176Nib c49176Nib = (C49176Nib) this.A00;
                if (c49176Nib.A07) {
                    if (obj != null) {
                        c49176Nib.A07 = false;
                    }
                    j = 0;
                } else {
                    j = 200;
                }
                return Long.valueOf(j);
            case 32:
                Throwable th = (Throwable) obj;
                ((C36934Hfk) A00(th, this)).A02(new C39365Inm(), th);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                InterfaceC44249KtV interfaceC44249KtVBGv = interfaceC50532OXf != null ? interfaceC50532OXf.BGv() : null;
                if (!(interfaceC44249KtVBGv instanceof Summary) || (summary = (Summary) interfaceC44249KtVBGv) == null) {
                    c39365Inm = new C39365Inm();
                } else {
                    LDC ldcA00 = LDD.A00(summary);
                    C36931Hfh c36931Hfh = new C36931Hfh("gql_fetcher");
                    c36931Hfh.A05(ldcA00.A02());
                    c36931Hfh.A04(ldcA00.A01());
                    c39365Inm = new C39363Ink(C05A.A0A(c36931Hfh.A02), C05A.A0A(c36931Hfh.A01));
                }
                if (interfaceC50532OXf == null || (ht46 = (HT4) interfaceC50532OXf.BAr()) == null) {
                    listA02 = C17700kr.A00;
                    ((C36934Hfk) this.A00).A01(c39365Inm, (interfaceC50532OXf != null || (ht4 = (HT4) interfaceC50532OXf.BAr()) == null || (ht42 = (HT4) ht4.A0L(1899520273, C36932Hfi.class, 1967750955)) == null || (ht43 = (HT4) ht42.A0M(12682726, C36933Hfj.class, 1596456715)) == null || (ht44 = (HT4) ht43.A0L(-1109308629, C44964LEn.class, -1360354387)) == null || (ht45 = (HT4) ht44.A0M(-566825208, C44963LEm.class, -1332377569)) == null) ? null : ht45.A0t(-1585474501), listA02, null);
                } else {
                    HT4 ht48 = (HT4) ht46.A0L(1899520273, C36932Hfi.class, 1967750955);
                    if (ht48 == null || (ht47 = (HT4) ht48.A0M(12682726, C36933Hfj.class, 1596456715)) == null || (immutableListA0c = ht47.A0c(-822903238, C45518LfG.class, 1948312375)) == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(AnonymousClass177.A1Q(immutableListA0c, 10));
                        Iterator it4 = immutableListA0c.iterator();
                        while (it4.hasNext()) {
                            arrayList.add(AbstractC165607oQ.A0H(AbstractC93734aB.A0V(it4), I8L.class, 747573145, 791027214));
                        }
                    }
                    listA02 = AbstractC36921HfV.A02(AbstractC36921HfV.A04(arrayList, LF1.A00, LF2.A00));
                    if (listA02 == null) {
                    }
                    if (interfaceC50532OXf != null) {
                        ((C36934Hfk) this.A00).A01(c39365Inm, (interfaceC50532OXf != null || (ht4 = (HT4) interfaceC50532OXf.BAr()) == null || (ht42 = (HT4) ht4.A0L(1899520273, C36932Hfi.class, 1967750955)) == null || (ht43 = (HT4) ht42.A0M(12682726, C36933Hfj.class, 1596456715)) == null || (ht44 = (HT4) ht43.A0L(-1109308629, C44964LEn.class, -1360354387)) == null || (ht45 = (HT4) ht44.A0M(-566825208, C44963LEm.class, -1332377569)) == null) ? null : ht45.A0t(-1585474501), listA02, null);
                    }
                }
                return C0Es.A00;
            case 34:
                Collection collection = (Collection) obj;
                C24750yX.A0G(collection, 0);
                Context context = (Context) this.A00;
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj3 : collection) {
                    File fileA0G = AnonymousClass001.A0G((String) obj3);
                    File cacheDir = context.getCacheDir();
                    C24750yX.A0C(cacheDir);
                    String path = fileA0G.getPath();
                    C24750yX.A0F(path);
                    int iA06 = C16K.A06(path);
                    String strA05 = C24750yX.A05(path, 0, iA06);
                    String strA18 = AbstractC93734aB.A18(path, iA06);
                    if (strA18.length() == 0) {
                        A1R = C17700kr.A00;
                    } else {
                        List listA0M = AbstractC18130li.A0M(strA18, new char[]{File.separatorChar}, 0);
                        A1R = AnonymousClass177.A1R(listA0M);
                        Iterator it5 = listA0M.iterator();
                        while (it5.hasNext()) {
                            A1R.add(AnonymousClass001.A0G(AnonymousClass001.A0h(it5)));
                        }
                    }
                    File fileA0G2 = AnonymousClass001.A0G(strA05);
                    C24750yX.A0G(A1R, 2);
                    String path2 = cacheDir.getPath();
                    C24750yX.A0F(path2);
                    int iA062 = C16K.A06(path2);
                    String strA052 = C24750yX.A05(path2, 0, iA062);
                    String strA182 = AbstractC93734aB.A18(path2, iA062);
                    if (strA182.length() == 0) {
                        A1R2 = C17700kr.A00;
                    } else {
                        List listA0M2 = AbstractC18130li.A0M(strA182, new char[]{File.separatorChar}, 0);
                        A1R2 = AnonymousClass177.A1R(listA0M2);
                        Iterator it6 = listA0M2.iterator();
                        while (it6.hasNext()) {
                            A1R2.add(AnonymousClass001.A0G(AnonymousClass001.A0h(it6)));
                        }
                    }
                    File fileA0G3 = AnonymousClass001.A0G(strA052);
                    C24750yX.A0G(A1R2, 2);
                    boolean zEquals = false;
                    if (fileA0G2.equals(fileA0G3) && A1R.size() >= A1R2.size()) {
                        zEquals = A1R.subList(0, A1R2.size()).equals(A1R2);
                    }
                    if (zEquals) {
                        arrayListA0t2.add(obj3);
                    }
                }
                return arrayListA0t2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return ((C4K7) this.A00).getItemViewType(AnonymousClass001.A01(obj)) != 1 ? LVB.A00 : LVC.A00;
            case 36:
                if (AnonymousClass001.A1U(obj)) {
                    C49119Ngq.A01((C49119Ngq) this.A00, true);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                throw AnonymousClass001.A0R("dismiss");
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C44871L9k c44871L9k = (C44871L9k) obj;
                if (c44871L9k != null) {
                    Object objA0e = AbstractC44810L6p.A0e(c44871L9k, 0);
                    C24750yX.A0K(objA0e, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                    Map map2 = (Map) objA0e;
                    C24750yX.A0G(map2, 0);
                    NDv nDv = new NDv();
                    nDv.A00 = AnonymousClass001.A0c("care_of", map2);
                    nDv.A05 = AnonymousClass001.A0c("street1", map2);
                    nDv.A06 = AnonymousClass001.A0c("street2", map2);
                    nDv.A01 = AnonymousClass001.A0c(ServerW3CShippingAddressConstants.CITY, map2);
                    nDv.A04 = AnonymousClass001.A0c("state", map2);
                    nDv.A07 = AnonymousClass001.A0c(ServerW3CShippingAddressConstants.POSTAL_CODE, map2);
                    nDv.A02 = AnonymousClass001.A0c("country", map2);
                    nDv.A03 = AnonymousClass001.A0c("id", map2);
                    Address address = new Address(nDv);
                    NE6 ne6 = new NE6();
                    ne6.A00 = address;
                    ne6.A0B = AnonymousClass001.A0c("credential_id", map2);
                    ne6.A07 = AnonymousClass001.A0c("card_association_name", map2);
                    String strA0c = AnonymousClass001.A0c("expiry_month", map2);
                    ne6.A04 = strA0c != null ? AbstractC18180ln.A0e(strA0c) : null;
                    String strA0c2 = AnonymousClass001.A0c("expiry_year", map2);
                    ne6.A05 = strA0c2 != null ? AbstractC18180ln.A0e(strA0c2) : null;
                    ne6.A0D = AnonymousClass001.A0c("last_four_digits", map2);
                    ne6.A09 = AnonymousClass001.A0c("card_image_url", map2);
                    ne6.A0C = AnonymousClass001.A0c("csc", map2);
                    ne6.A0A = AnonymousClass001.A0c("card_number", map2);
                    ne6.A03 = (Boolean) map2.get("is_default");
                    ne6.A02 = (Boolean) map2.get("is_device_bound");
                    CardDetails cardDetails = new CardDetails(ne6);
                    MZY mzy = (MZY) this.A00;
                    NG9 ng9 = mzy.A01;
                    N4U.A00(ng9, new BTK(EnumC99524kr.A06, C0RG.A00, C0RG.A01), cardDetails, null);
                    C46102LqD c46102LqD = ng9.A07.A0A;
                    Integer num = C0RG.A0C;
                    C24750yX.A0G(num, 0);
                    c46102LqD.A05 = num;
                    mzy.A00();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                String str4 = (String) obj;
                JSONArray jSONArray = ((JSONObject) this.A00).getJSONArray(str4);
                C24750yX.A0C(jSONArray);
                C066307b c066307bA09 = AbstractC066207a.A09(0, jSONArray.length());
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                Iterator it7 = c066307bA09.iterator();
                while (it7.hasNext()) {
                    arrayListA1R.add(jSONArray.getJSONObject(AbstractC22352AkD.A03(it7)));
                }
                return C09O.A0A(new C22373AkZ(str4, 2), AbstractC12100Xa.A0H(arrayListA1R));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                String strA0v2 = AbstractC22356AkH.A0v(obj);
                JSONObject jSONObject2 = (JSONObject) this.A00;
                if (!jSONObject2.has(strA0v2)) {
                    return C21100r6.A00;
                }
                JSONArray jSONArray2 = jSONObject2.getJSONArray(strA0v2);
                C24750yX.A0C(jSONArray2);
                C066307b c066307bA092 = AbstractC066207a.A09(0, jSONArray2.length());
                ArrayList arrayListA1R2 = AnonymousClass177.A1R(c066307bA092);
                Iterator it8 = c066307bA092.iterator();
                while (it8.hasNext()) {
                    arrayListA1R2.add(jSONArray2.getJSONObject(AbstractC22352AkD.A03(it8)));
                }
                return C09O.A0A(new C22373AkZ(strA0v2, 3), AbstractC12100Xa.A0H(arrayListA1R2));
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((C41875Jqv) A00(obj, this)).A01 = obj;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                String str5 = (String) obj;
                Object obj4 = ((JSONObject) this.A00).get(str5);
                if (!(obj4 instanceof String) || AbstractC18130li.A0Q((CharSequence) obj4)) {
                    return null;
                }
                return C18N.A17(str5, AbstractC93744aC.A0r((String) obj4));
            case 44:
                A01((C2H4) obj);
                return C0Es.A00;
            case 45:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C24750yX.A0G(c27484Cvt, 0);
                c27484Cvt.A00();
                throw AnonymousClass001.A0R("setValue");
            case 46:
                ((C2JG) this.A00).A03(obj);
                return C0Es.A00;
            case 47:
                ((Number) obj).intValue();
                throw AnonymousClass001.A0R("setValue");
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("onCvvFailedClearInputMethod");
            case 49:
                ContactEntryModel contactEntryModel = (ContactEntryModel) obj;
                C45167LUj c45167LUj = (C45167LUj) A00(contactEntryModel, this);
                NG9 ng92 = c45167LUj.A02;
                BTP btp = ng92.A07.A08.A00;
                ContactValuesModel contactValuesModel2 = contactEntryModel.A00;
                Map mapA06 = AbstractC100254m8.A06(contactValuesModel2);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator itA122 = AnonymousClass001.A12(mapA06);
                while (itA122.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA122);
                    Object key = entryA13.getKey();
                    ContactEntryModel contactEntryModel2 = c45167LUj.A01;
                    if (contactEntryModel2 == null || (contactValuesModel = contactEntryModel2.A00) == null) {
                        contactValuesModel = new ContactValuesModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    }
                    if (!C24750yX.areEqual(AbstractC100254m8.A06(contactValuesModel).get(key), AbstractC100254m8.A06(contactValuesModel2).get(key))) {
                        AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
                    }
                }
                NHF.A00(null, ng92, btp, AbstractC12100Xa.A0m(linkedHashMapA10.keySet()));
                int i5 = c45167LUj.A00;
                AbstractC48722NNi.A02(contactEntryModel, ng92);
                AbstractC47052MbW.A00(ng92.A07, null, ng92.A0D, true);
                N4S.A00(new C49112Ngi(contactEntryModel, ng92, i5), contactEntryModel, EnumC46598MHg.A07, ng92);
                c45167LUj.A05();
                return C0Es.A00;
        }
    }
}
