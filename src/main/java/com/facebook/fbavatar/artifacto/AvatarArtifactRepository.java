package com.facebook.fbavatar.artifacto;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.artifacto.datasource.AvatarArtifactMsys;
import com.facebook.fbavatar.artifacto.datasource.AvatarArtifactMsysExtensionsKt$awaitTimeout$2;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import kotlinx.serialization.json.JsonPrimitive;
import p000X.AbstractC061004r;
import p000X.AbstractC08010Dg;
import p000X.AbstractC16250gj;
import p000X.AbstractC18130li;
import p000X.AbstractC18180ln;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22644Ap6;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC51127Okb;
import p000X.AbstractC62092re;
import p000X.AbstractC81153pm;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0C9;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22440Alf;
import p000X.C22460Am0;
import p000X.C22571Anq;
import p000X.C22587Ao6;
import p000X.C22621Aoh;
import p000X.C22625Aon;
import p000X.C22643Ap5;
import p000X.C22645Ap7;
import p000X.C22655ApH;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27655CzQ;
import p000X.C27791Ba;
import p000X.C4AO;
import p000X.C56323S0r;
import p000X.C5I4;
import p000X.C5Qk;
import p000X.C5U8;
import p000X.E60;
import p000X.EnumC118355hZ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC30036E5z;
import p000X.InterfaceExecutorC879147r;
import p000X.LAD;

/* loaded from: classes6.dex */
public final class AvatarArtifactRepository {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public AvatarArtifactRepository(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A05 = contextA0H;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 82623);
        this.A01 = C273318u.A00(82631);
        this.A02 = C273318u.A00(82632);
        this.A00 = C27791Ba.A00(contextA0H, 82546);
        this.A04 = C273318u.A00(82630);
    }

    public static final C22440Alf A00(InterfaceC30036E5z interfaceC30036E5z, AvatarArtifactRepository avatarArtifactRepository, E60 e60, List list) {
        String strA00;
        C24750yX.A0G(interfaceC30036E5z, 0);
        AvatarArtifactMsys avatarArtifactMsys = (AvatarArtifactMsys) C273418w.A0D(avatarArtifactRepository.A03);
        String strA002 = ((C22625Aon) C273418w.A0D(avatarArtifactRepository.A01)).A00(interfaceC30036E5z);
        if (e60 != null) {
            C273418w.A0G(avatarArtifactRepository.A02);
            strA00 = C27655CzQ.A00(e60);
        } else {
            strA00 = null;
        }
        return C22440Alf.A00(avatarArtifactRepository, AbstractC22355AkG.A0c(new C22587Ao6(null, AbstractC08010Dg.A01.A06(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, LocationComponentCompassEngine.SENSOR_DELAY_MICROS), 1), C22440Alf.A00(avatarArtifactMsys, AbstractC81153pm.A00(new C22621Aoh(avatarArtifactMsys, strA002, strA00, list.isEmpty() ? null : C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list, null)), C5U8.A00), 1)), 0);
    }

    public static final List A01(AvatarArtifactRepository avatarArtifactRepository, List list) {
        JsonObject jsonObject;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveA07;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C22643Ap5 c22643Ap5 = (C22643Ap5) it.next();
            C22655ApH c22655ApH = (C22655ApH) avatarArtifactRepository.A04.A00.get();
            C24750yX.A0G(c22643Ap5, 0);
            C0M4 c0m4 = c22655ApH.A00.A00;
            String strA04 = ((C0C9) c0m4.get()).A04(c22643Ap5.A08, c22643Ap5.A0G, c22643Ap5.A0E, false);
            C22645Ap7 c22645Ap7 = null;
            if (strA04 != null) {
                try {
                    Uri uriA04 = C0C4.A04(strA04);
                    if (uriA04 != null) {
                        String strA042 = ((C0C9) c0m4.get()).A04(c22643Ap5.A09, c22643Ap5.A0M, c22643Ap5.A0K, false);
                        if (strA042 != null) {
                            Long lA0g = null;
                            Uri uriA042 = C0C4.A04(strA042);
                            if (uriA042 != null) {
                                String str = c22643Ap5.A0J;
                                String str2 = c22643Ap5.A0H;
                                int i = c22643Ap5.A01;
                                int i2 = c22643Ap5.A00;
                                String str3 = c22643Ap5.A0N;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                List listA0N = AbstractC18130li.A0N(str3, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0N, 10));
                                Iterator it2 = listA0N.iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(AbstractC18130li.A0A((String) it2.next()).toString());
                                }
                                String str4 = c22643Ap5.A0A;
                                String str5 = c22643Ap5.A0I;
                                List listA0N2 = AbstractC18130li.A0N(str5 != null ? str5 : "", new String[]{";"}, 0);
                                ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(listA0N2, 10));
                                Iterator it3 = listA0N2.iterator();
                                while (it3.hasNext()) {
                                    arrayList2.add(AbstractC18130li.A0A((String) it3.next()).toString());
                                }
                                Long l = c22643Ap5.A07;
                                String str6 = c22643Ap5.A0B;
                                if (str6 != null && (jsonObject = (JsonObject) C5I4.A03.A00(str6, JsonObjectSerializer.A01)) != null && (jsonElement = (JsonElement) jsonObject.get("sticker_id")) != null) {
                                    SerialDescriptor serialDescriptor = AbstractC51127Okb.A00;
                                    if (!(jsonElement instanceof JsonPrimitive) || (jsonPrimitiveA07 = (JsonPrimitive) jsonElement) == null) {
                                        jsonPrimitiveA07 = AbstractC51127Okb.A07(jsonElement);
                                    }
                                    String strA00 = jsonPrimitiveA07.A00();
                                    if (strA00 != null) {
                                        lA0g = AbstractC18180ln.A0g(strA00);
                                    }
                                }
                                C22571Anq c22571Anq = new C22571Anq(lA0g, 5);
                                EnumC118355hZ enumC118355hZA00 = AbstractC22644Ap6.A00(c22643Ap5.A0F);
                                if (enumC118355hZA00 != null) {
                                    Integer num = c22643Ap5.A03;
                                    Integer num2 = c22643Ap5.A02;
                                    EnumC118355hZ enumC118355hZA002 = AbstractC22644Ap6.A00(c22643Ap5.A0L);
                                    if (enumC118355hZA002 != null) {
                                        c22645Ap7 = new C22645Ap7(uriA04, uriA042, c22571Anq, enumC118355hZA00, enumC118355hZA002, num, num2, c22643Ap5.A05, c22643Ap5.A04, l, c22643Ap5.A06, str, str2, str4, c22643Ap5.A0D, c22643Ap5.A0C, arrayList2, arrayList, i, i2);
                                    }
                                }
                            }
                        }
                    }
                } catch (SecurityException unused) {
                }
            }
            if (c22645Ap7 != null) {
                arrayListA0t.add(c22645Ap7);
            }
        }
        return arrayListA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC30036E5z interfaceC30036E5z, E60 e60, List list, InterfaceC09350Kg interfaceC09350Kg, int i) throws Throwable {
        C22460Am0 c22460Am0;
        String strA00;
        AvatarArtifactRepository avatarArtifactRepository;
        if (C22460Am0.A02(15, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i2 = c22460Am0.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 15);
            }
        }
        Object objA01 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i3 = c22460Am0.A00;
        if (i3 == 0) {
            C0AX.A01(objA01);
            AvatarArtifactMsys avatarArtifactMsys = (AvatarArtifactMsys) C273418w.A0D(this.A03);
            String strA002 = ((C22625Aon) C273418w.A0D(this.A01)).A00(interfaceC30036E5z);
            if (e60 != null) {
                C273418w.A0G(this.A02);
                strA00 = C27655CzQ.A00(e60);
            } else {
                strA00 = null;
            }
            c22460Am0.A01 = this;
            c22460Am0.A00 = 1;
            objA01 = avatarArtifactMsys.A01(strA002, strA00, list, c22460Am0, i);
            if (objA01 == c0ay) {
                return c0ay;
            }
            avatarArtifactRepository = this;
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            avatarArtifactRepository = (AvatarArtifactRepository) c22460Am0.A01;
            C0AX.A01(objA01);
        }
        return A01(avatarArtifactRepository, (List) objA01);
    }

    public final Object A03(InterfaceC30036E5z interfaceC30036E5z, String str, List list, InterfaceC09350Kg interfaceC09350Kg, String[] strArr) throws Throwable {
        C5Qk c5Qk;
        ArrayList arrayListA1E = AbstractC16250gj.A1E(str);
        arrayListA1E.addAll(AbstractC061004r.A0D(strArr));
        AvatarArtifactMsys avatarArtifactMsys = (AvatarArtifactMsys) C273418w.A0D(this.A03);
        String strA00 = ((C22625Aon) C273418w.A0D(this.A01)).A00(interfaceC30036E5z);
        if (list != null) {
            C273418w.A0G(this.A02);
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(C27655CzQ.A00((E60) it.next()));
            }
            c5Qk = avatarArtifactMsys.A01.A00(strA00, arrayListA1R, arrayListA1E);
        } else {
            LAD lad = avatarArtifactMsys.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(lad, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rA0P, new C56323S0r(lad, mailboxFutureImplA042, mailboxFutureImplA04, arrayListA1E, strA00, 0), false);
            c5Qk = new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042);
        }
        C4AO c4ao = c5Qk.A01;
        C24750yX.A0C(c4ao);
        Object objA00 = AbstractC42681u7.A00(interfaceC09350Kg, AbstractC22353AkE.A14(), new AvatarArtifactMsysExtensionsKt$awaitTimeout$2(c4ao, avatarArtifactMsys.A03, null, null, null, avatarArtifactMsys.A00));
        C0AY c0ay = C0AY.A02;
        if (objA00 != c0ay) {
            objA00 = C0Es.A00;
        }
        return objA00 != c0ay ? C0Es.A00 : objA00;
    }
}
