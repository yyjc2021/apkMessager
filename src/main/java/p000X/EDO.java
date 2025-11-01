package p000X;

import android.content.Context;
import android.media.MediaScannerConnection;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.user.model.User;
import com.google.common.base.Absent;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EDO implements Callable {

    /* renamed from: $t */
    public final int f1625$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public EDO(Object obj, Object obj2, int i) {
        this.f1625$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static ListenableFuture A00(AnonymousClass469 anonymousClass469, Object obj, Object obj2, int i) {
        return anonymousClass469.submit(new EDO(obj, obj2, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0491 A[SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws ExecutionException, IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, ParseException, InvocationTargetException {
        AnonymousClass573 anonymousClass573A00;
        String str;
        SimpleDateFormat simpleDateFormat;
        Date date;
        InterfaceC162297iV interfaceC162297iVA00;
        String str2;
        C34342GIy c34342GIy;
        C5VS c5vs;
        switch (this.f1625$t) {
            case 0:
                F4O f4o = (F4O) this.A01;
                CallerContext callerContext = F4O.A14;
                return ((C45611zV) C273418w.A0D(f4o.A0Y)).A0D(f4o.requireContext(), (FbUserSession) this.A00).get();
            case 1:
                return ((C463822g) AbstractC165617oR.A0o(this.A00)).A03(ImmutableList.m410of(), AbstractC93744aC.A0Y((Number) ((B4A) this.A01).A04.getValue()), null);
            case 2:
                C36001gz c36001gz = (C36001gz) this.A00;
                ImmutableList immutableList = (ImmutableList) this.A01;
                C36601i2 c36601i2A00 = C36001gz.A00(c36001gz, C36001gz.A01(c36001gz));
                C06A c06aA0E = ECF.A0E(immutableList.size());
                ImmutableMap immutableMapA00 = AbstractC82203rg.A00(c36601i2A00);
                int size = immutableList.size();
                for (int i = 0; i < size; i++) {
                    Object obj = immutableList.get(i);
                    C4LD c4ld = (C4LD) immutableMapA00.get(obj);
                    c06aA0E.put(obj, Float.valueOf(c4ld != null ? c4ld.A00 : 0.0f));
                }
                return c06aA0E;
            case 3:
                ((GSF) this.A00).A05((FbUserSession) this.A01, null, Absent.INSTANCE, "MQTT_CONNECTED");
                return null;
            case 4:
                EDR edr = (EDR) this.A00;
                Boolean bool = (Boolean) this.A01;
                FbUserSession fbUserSession = edr.A01;
                boolean zBooleanValue = bool.booleanValue();
                EDX edx = (EDX) AbstractC272018e.A09(edr.A00, 98339);
                boolean zA1X = C18N.A1X(C1CO.A08(), 36325446115416552L);
                C46M c46m = edx.A06;
                ArrayList arrayListB3L = c46m.B3L();
                edx.A02.get();
                List listB91 = c46m.B91(C1Vd.A00(AbstractC30207EDa.A00, C1CO.A0B(fbUserSession, 0), 15));
                HashSet hashSetA0x = AnonymousClass001.A0x();
                hashSetA0x.addAll(arrayListB3L);
                hashSetA0x.addAll(listB91);
                C118305hR c118305hR = edx.A04;
                C472926b c472926b = edx.A00;
                ImmutableList immutableList2 = C18N.A1X(C1CO.A09(edx.A01), 2342156201787333470L) ? C26W.A04 : C26W.A05;
                ImmutableList immutableListSubList = AnonymousClass649.A00(fbUserSession, AbstractC48232An.A01, (AnonymousClass649) edx.A03.get(), EnumC36231hP.A0B, null, AnonymousClass001.A0v(hashSetA0x)).A00;
                if (immutableListSubList.size() > 200) {
                    immutableListSubList = immutableListSubList.subList(0, 200);
                }
                C473126d c473126dA00 = c472926b.A00("active now and recently active users");
                c473126dA00.A05 = immutableList2;
                c473126dA00.A06 = immutableListSubList;
                c473126dA00.A01 = EnumC473326g.A03;
                c473126dA00.A0I = true;
                c473126dA00.A00 = -1;
                ListenableFuture listenableFutureA01 = C2AA.A01(new EKH(1, arrayListB3L, fbUserSession, edx), c118305hR.A01(fbUserSession, c473126dA00));
                if (zA1X) {
                    listenableFutureA01 = C1E6.A09(listenableFutureA01.get());
                }
                return C2AA.A01(new EKG(0, edr, zBooleanValue), listenableFutureA01);
            case 5:
                PickMediaDialogFragment pickMediaDialogFragment = (PickMediaDialogFragment) this.A00;
                List list = (List) this.A01;
                pickMediaDialogFragment.A06.A00();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    MediaScannerConnection.scanFile(pickMediaDialogFragment.getContext(), new String[]{AbstractC93734aB.A0q(it).A0G.getPath()}, null, null);
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it2);
                    if (C5VN.A04(mediaResourceA0q)) {
                        c5vs = null;
                    } else {
                        c5vs = C5VS.A00();
                        c5vs.A08(mediaResourceA0q);
                        C5VN c5vn = pickMediaDialogFragment.A0B;
                        FbUserSession fbUserSession2 = pickMediaDialogFragment.A04;
                        AnonymousClass066.A00(fbUserSession2);
                        c5vn.A0C(fbUserSession2, c5vs);
                    }
                    if (mediaResourceA0q.A0Z.equals(MediaResourceSendSource.A03)) {
                        if (c5vs == null) {
                            c5vs = new C5VS();
                            c5vs.A08(mediaResourceA0q);
                        }
                        c5vs.A0Z = new MediaResourceSendSource(C5VY.A0B, C5VZ.A07);
                    } else {
                        if (c5vs != null) {
                        }
                        builder.add((Object) mediaResourceA0q);
                    }
                    mediaResourceA0q = AbstractC93734aB.A0p(c5vs);
                    builder.add((Object) mediaResourceA0q);
                }
                return builder.build();
            case 6:
            case 7:
            default:
                return Boolean.valueOf(((C48652NEq) this.A00).A01((List) this.A01));
            case 8:
                ThreadKey threadKey = (ThreadKey) this.A01;
                if (threadKey == null) {
                    return null;
                }
                C2BO c2bo = ((F2j) this.A00).A09;
                HashSet hashSetA13 = ECH.A13(threadKey, 0);
                hashSetA13.add(threadKey);
                Object obj2 = c2bo.A04.get();
                if (obj2 == null) {
                    throw AnonymousClass001.A0O();
                }
                Context context = (Context) obj2;
                ImmutableList immutableListA01 = ((C100914nU) AbstractC29061Hl.A04(context, c2bo.A00, 49389)).A01(hashSetA13);
                C24750yX.A0C(immutableListA01);
                if (!immutableListA01.isEmpty()) {
                    return immutableListA01.get(0);
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                builderA0x.add((Object) C18O.A0g(threadKey));
                GT2 gt2 = (GT2) C273318u.A05(context, 99426);
                GRd gRd = (GRd) C273318u.A05(context, 99294);
                ImmutableList immutableListA08 = gt2.A08(builderA0x.build());
                C24750yX.A0C(immutableListA08);
                if (immutableListA08.isEmpty()) {
                    return null;
                }
                return gRd.A03((C34181GBe) AbstractC93744aC.A0g(immutableListA08, 0));
            case 9:
                ((Future) this.A01).get();
                return ((Future) this.A00).get();
            case 10:
                C30242EEp c30242EEp = (C30242EEp) this.A01;
                FXz fXz = (FXz) c30242EEp.A07.get();
                C33902Fxr c33902Fxr = c30242EEp.A0N;
                ImmutableList immutableList3 = (ImmutableList) this.A00;
                C24750yX.A0G(c33902Fxr, 1);
                C24750yX.A0G(immutableList3, 2);
                FZt fZt = new FZt();
                fZt.A02 = c33902Fxr;
                fZt.A03 = immutableList3;
                fZt.A00 = 2;
                fZt.A01 = 5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession3 = c30242EEp.A01;
                C24750yX.A0G(fbUserSession3, 1);
                ((HP2) C273318u.A05(fXz.A00, 98558)).DC7(fbUserSession3, new C35154GlU(fbUserSession3, fZt, fXz, new C0CN()), EnumC476227t.A03);
                return null;
            case 11:
                try {
                    c34342GIy = (C34342GIy) this.A00;
                    c34342GIy.A04.get();
                    C1OB c1obA02 = C1O9.A02((FbUserSession) this.A01);
                    C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31388Eln.class, null, "SpectraAccountsQuery", null, "fbandroid", null, 1915962796, 0, 3323913363L, 3323913363L, false, true));
                    ECI.A1J(c84793wtA0F);
                    AbstractC93734aB.A1N(c84793wtA0F, 4239061686320600L);
                    AbstractC1519679d abstractC1519679d = (AbstractC1519679d) AbstractC100424mS.A01(FQL.class, c1obA02.A06(c84793wtA0F));
                    C31388Eln c31388Eln = abstractC1519679d != null ? (C31388Eln) abstractC1519679d.A03 : null;
                    synchronized (c34342GIy) {
                        c34342GIy.A01 = c31388Eln;
                        c34342GIy.A00 = C18P.A0D(c34342GIy.A03);
                        c34342GIy.A02 = null;
                    }
                } catch (FQL unused) {
                    c34342GIy = (C34342GIy) this.A00;
                    synchronized (c34342GIy) {
                        c34342GIy.A02 = null;
                    }
                }
                return c34342GIy.A01;
            case 12:
                C34664GdI c34664GdI = (C34664GdI) this.A01;
                ImmutableCollection immutableCollection = (ImmutableCollection) this.A00;
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                while (c4ggA0e.hasNext()) {
                    GLB glb = (GLB) c4ggA0e.next();
                    String str3 = glb.A02;
                    if (str3 != null && str3.length() != 0) {
                        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                        C48332Ba c48332Ba = (C48332Ba) c34664GdI.A04.get();
                        String str4 = glb.A02;
                        if (str4 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        User userA0f = ECI.A0f(c48332Ba, str4);
                        if (userA0f == null) {
                            anonymousClass573A00 = null;
                        } else {
                            AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                            anonymousClass572.A03(((C36571hz) c34664GdI.A02.get()).A0Q(userA0f));
                            anonymousClass572.A02(ECF.A0v(c34664GdI.A03));
                            anonymousClass573A00 = anonymousClass572.A00();
                        }
                        c1083656wA0c.A03 = anonymousClass573A00;
                        try {
                            String str5 = glb.A02;
                            c1083656wA0c.A00 = (str5 == null || str5.length() == 0) ? -1L : Long.parseLong(str5);
                            c1083656wA0c.A08(glb.A03);
                            if (!glb.A0A || (str2 = glb.A04) == null) {
                                String str6 = glb.A05;
                                String strA0l = glb.A01;
                                if (strA0l != null) {
                                    if (strA0l.length() != 0) {
                                        try {
                                            simpleDateFormat = c34664GdI.A0H;
                                            date = c34664GdI.A0G.parse(strA0l);
                                        } catch (NullPointerException e) {
                                            e = e;
                                            str = "unable to reformat, switching to default";
                                            C18960nH.A0H(C34664GdI.__redex_internal_original_name, str, e);
                                            strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A06(c34664GdI.A07), strA0l, 2132019306);
                                            if (strA0l == null) {
                                            }
                                            if (str6 == null) {
                                                interfaceC162297iVA00 = AnonymousClass570.A00(strA0l);
                                                c1083656wA0c.A02 = interfaceC162297iVA00;
                                                C273418w.A0G(c34664GdI.A07);
                                                EVd eVd = c34664GdI.A0D;
                                                A2L a2l = (A2L) C273418w.A0D(c34664GdI.A06);
                                                C48332Ba c48332Ba2 = (C48332Ba) ECG.A0s(c34664GdI.A04);
                                                C24750yX.A0G(eVd, 3);
                                                AbstractC93754aD.A1M(a2l, c48332Ba2);
                                                C35571GuY c35571GuY = new C35571GuY();
                                                c35571GuY.A00 = glb;
                                                c35571GuY.A01 = eVd;
                                                c35571GuY.A02 = c34664GdI;
                                                c35571GuY.A03 = a2l;
                                                c35571GuY.A04 = c48332Ba2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c1083656wA0c.A04 = c35571GuY;
                                                c1083656wA0c.A05(ECF.A0v(c34664GdI.A03));
                                                AbstractC22354AkF.A1V(c1083656wA0c, builderA0x2);
                                            }
                                        } catch (ParseException e2) {
                                            e = e2;
                                            str = "unable to reformat internal date, switching to default";
                                            C18960nH.A0H(C34664GdI.__redex_internal_original_name, str, e);
                                            strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A06(c34664GdI.A07), strA0l, 2132019306);
                                            if (strA0l == null) {
                                            }
                                            if (str6 == null) {
                                            }
                                        }
                                        if (date == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                            break;
                                        } else {
                                            strA0l = simpleDateFormat.format(date);
                                            strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A06(c34664GdI.A07), strA0l, 2132019306);
                                            if (strA0l == null) {
                                            }
                                        }
                                    }
                                    if (str6 == null || str6.length() == 0 || glb.A03.equals(str6)) {
                                        interfaceC162297iVA00 = AnonymousClass570.A00(strA0l);
                                    } else {
                                        AnonymousClass571 anonymousClass571A00 = AnonymousClass570.A00(AbstractC10760Rg.A0Z(" \u00b7 ", strA0l));
                                        AnonymousClass571 anonymousClass571A002 = AnonymousClass570.A00(str6);
                                        if (anonymousClass571A00 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (anonymousClass571A002 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        C152467Be c152467Be = new C152467Be(anonymousClass571A00, null, true);
                                        C152467Be c152467Be2 = new C152467Be(anonymousClass571A002, null, false);
                                        Integer num = C0RG.A01;
                                        ImmutableList immutableListM412of = ImmutableList.m412of((Object) c152467Be2, (Object) c152467Be);
                                        C24750yX.A0C(immutableListM412of);
                                        interfaceC162297iVA00 = EML.A00(immutableListM412of, num, false);
                                    }
                                }
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            interfaceC162297iVA00 = AnonymousClass570.A00(str2);
                            c1083656wA0c.A02 = interfaceC162297iVA00;
                            C273418w.A0G(c34664GdI.A07);
                            EVd eVd2 = c34664GdI.A0D;
                            A2L a2l2 = (A2L) C273418w.A0D(c34664GdI.A06);
                            C48332Ba c48332Ba22 = (C48332Ba) ECG.A0s(c34664GdI.A04);
                            C24750yX.A0G(eVd2, 3);
                            AbstractC93754aD.A1M(a2l2, c48332Ba22);
                            C35571GuY c35571GuY2 = new C35571GuY();
                            c35571GuY2.A00 = glb;
                            c35571GuY2.A01 = eVd2;
                            c35571GuY2.A02 = c34664GdI;
                            c35571GuY2.A03 = a2l2;
                            c35571GuY2.A04 = c48332Ba22;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1083656wA0c.A04 = c35571GuY2;
                            c1083656wA0c.A05(ECF.A0v(c34664GdI.A03));
                            AbstractC22354AkF.A1V(c1083656wA0c, builderA0x2);
                        } catch (NumberFormatException e3) {
                            C18960nH.A0S(C34664GdI.__redex_internal_original_name, e3, "user id/phone-number is null/empty when trying to parse the id");
                            throw e3;
                        }
                    }
                }
                return C1C4.A01(builderA0x2);
            case 13:
                return Boolean.valueOf(((C4DS) ((C34214GCw) this.A00).A00.get()).A02((Locale) this.A01));
            case 14:
                C34214GCw c34214GCw = (C34214GCw) this.A00;
                try {
                    synchronized (((C40941qe) c34214GCw.A02.get())) {
                    }
                    return new C28551Ff(true, null);
                } catch (Exception e4) {
                    C18960nH.A0H("i18n_IFbResourcesPreparerImpl", "Exception downloading RN resource", e4);
                    C273418w.A0C(((G7W) c34214GCw.A01.get()).A00).markerAnnotate(30474249, "rn_download_fail", e4.toString());
                    return new C28551Ff(false, e4);
                }
        }
    }
}
