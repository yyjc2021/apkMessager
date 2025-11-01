package p000X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.neo.plugins.banner.mkbotthreadbanner.MkBotThreadBanner;
import com.facebook.payments.auth.BioPromptContent;
import com.facebook.payments.auth.pin.newpinv2.PaymentPinV2Activity;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.service.model.cards.AddPaymentCardResult;
import com.facebook.proxygen.TraceFieldType;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O54 implements C4LW {

    /* renamed from: $t */
    public final int f3008$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public O54(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3008$t = i;
        this.A00 = obj4;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A01 = obj;
    }

    public static SettableFuture A00(C0M4 c0m4) {
        return C48618NCq.A00((C48618NCq) c0m4.get(), EnumC60882pR.A02, new ArrayList());
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        InterfaceC44543KyP interfaceC44543KyP;
        switch (this.f3008$t) {
            case 0:
                interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                if (interfaceC44543KyP != null) {
                    C273418w.A0G((C273418w) this.A00);
                    break;
                } else {
                    return;
                }
            case 1:
                C273418w.A0G((C273418w) this.A00);
                interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                break;
            case 2:
                C18960nH.A0H("CloakingDetectionBrowserResourceExtractor", "Exception when getting GraphQL custom sampling", th);
                return;
            case 3:
                ((C0VE) this.A03).onFailure(new C0UM("Unable to retrieve remote keys", th));
                return;
            case 4:
                ((LC1) this.A02).A00();
                return;
            case 5:
                C46335Lwv c46335Lwv = (C46335Lwv) this.A00;
                c46335Lwv.A09.A08((PaymentsFlowStep) this.A02, c46335Lwv.A00, c46335Lwv.A01, th);
                ServiceException serviceExceptionA00 = th instanceof ServiceException ? (ServiceException) th : ServiceException.A00(th);
                C18960nH.A0H("NuxActionController", "Failed to create nonce", serviceExceptionA00);
                if (serviceExceptionA00.errorCode != EnumC37701k2.CANCELLED) {
                    ((InterfaceC50567OZc) this.A01).BQv(serviceExceptionA00, (OYj) this.A03, true);
                    return;
                }
                return;
            case 6:
                ServiceException serviceExceptionA002 = ServiceException.A00(th);
                NxS nxS = (NxS) this.A00;
                C6UO c6uo = nxS.A0B;
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                MZp mZpA00 = NEc.A00(nxS.A03, "fail");
                mZpA00.A01(MLA.A0B);
                mZpA00.A00.A0E("error_message", serviceExceptionA002.getCause() == null ? null : serviceExceptionA002.getCause().toString());
                mZpA00.A00.A0E(TraceFieldType.ErrorCode, serviceExceptionA002.errorCode.toString());
                c6uo.A06(mZpA00);
                Context context = nxS.A05;
                AbstractC93764aE.A13(fbUserSession, context, th);
                AbstractC48732NOf.A01(context, fbUserSession, AbstractC48732NOf.A00, th);
                return;
            case 7:
                AbstractC44810L6p.A1H(AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), this.A00), (InterfaceC44543KyP) this.A02, this.A01);
                return;
            default:
                return;
        }
        C44871L9k c44871L9k = C44871L9k.A01;
        C24750yX.A0D(c44871L9k);
        C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
        C18P.A1I(c44871L9k, c36624HaZ);
        AbstractC36680HbT.A00(c36624HaZ, c44871L9k, interfaceC44543KyP);
    }

    /* JADX WARN: Removed duplicated region for block: B:1077:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:1087:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:1089:0x085d  */
    /* JADX WARN: Removed duplicated region for block: B:1104:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:1106:0x092b  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C0VE c0ve;
        Throwable c0um;
        Object objBAr;
        InterfaceC44543KyP interfaceC44543KyP;
        Object[] objArr;
        Object objA0x;
        C44871L9k c44871L9k;
        boolean zA1V;
        int iA0A;
        int iA0A2;
        NGl nGlA0C;
        boolean zA1V2;
        ImmutableList immutableListA01;
        NGl nGlA0C2;
        boolean zA1V3;
        boolean zA1V4;
        boolean zA1V5;
        int iA0A3;
        boolean zA1V6;
        int iA0A4;
        int iA0A5;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        C47981MrW c47981MrW;
        Object obj2;
        C45905LmB c45905LmB;
        byte[] bytes;
        AnonymousClass416 anonymousClass416A00;
        int i;
        Object obj3;
        HT4 ht4A0J4;
        byte[] bytes2;
        String strA0t;
        try {
            switch (this.f3008$t) {
                case 0:
                    C30333EIp c30333EIp = (C30333EIp) obj;
                    if (c30333EIp != null) {
                        Integer num = c30333EIp.A03;
                        if (num != C0RG.A0Y || (interfaceC44543KyP = (InterfaceC44543KyP) this.A02) == null) {
                            if (num == C0RG.A0N) {
                                C273418w.A0G((C273418w) this.A00);
                                interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
                                objArr = new Object[1];
                                objA0x = c30333EIp.A05;
                                objArr[0] = objA0x;
                                c44871L9k = new C44871L9k((List) AbstractC16250gj.A1E(objArr));
                                C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
                                C18P.A1I(c44871L9k, c36624HaZ);
                                AbstractC36680HbT.A00(c36624HaZ, c44871L9k, interfaceC44543KyP);
                                break;
                            }
                        } else {
                            C273418w.A0G((C273418w) this.A00);
                            c44871L9k = C44871L9k.A01;
                            C24750yX.A0D(c44871L9k);
                            C36624HaZ c36624HaZ2 = (C36624HaZ) this.A01;
                            C18P.A1I(c44871L9k, c36624HaZ2);
                            AbstractC36680HbT.A00(c36624HaZ2, c44871L9k, interfaceC44543KyP);
                        }
                    }
                    break;
                case 1:
                    C30333EIp c30333EIp2 = (C30333EIp) obj;
                    if (c30333EIp2 != null) {
                        Integer num2 = c30333EIp2.A03;
                        if (num2 == C0RG.A0Y) {
                            C273418w.A0G((C273418w) this.A00);
                            interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                            c44871L9k = C44871L9k.A01;
                            C24750yX.A0D(c44871L9k);
                            C36624HaZ c36624HaZ22 = (C36624HaZ) this.A01;
                            C18P.A1I(c44871L9k, c36624HaZ22);
                            AbstractC36680HbT.A00(c36624HaZ22, c44871L9k, interfaceC44543KyP);
                            break;
                        } else if (num2 == C0RG.A0N) {
                            C273418w.A0G((C273418w) this.A00);
                            interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
                            objArr = new Object[1];
                            objA0x = C18O.A0x("media_id", c30333EIp2.A05);
                            objArr[0] = objA0x;
                            c44871L9k = new C44871L9k((List) AbstractC16250gj.A1E(objArr));
                            C36624HaZ c36624HaZ222 = (C36624HaZ) this.A01;
                            C18P.A1I(c44871L9k, c36624HaZ222);
                            AbstractC36680HbT.A00(c36624HaZ222, c44871L9k, interfaceC44543KyP);
                        }
                    }
                    break;
                case 2:
                    O6C o6c = (O6C) obj;
                    C48694NKw c48694NKw = (C48694NKw) this.A00;
                    C0M4 c0m4 = c48694NKw.A04;
                    NE5 ne5 = (NE5) c0m4.get();
                    if (ne5.A06) {
                        zA1V = ne5.A05;
                    } else {
                        zA1V = C18N.A1V(C1DO.A09, ne5.A0C, 36310314950787326L);
                        ne5.A05 = zA1V;
                        ne5.A06 = true;
                    }
                    if (zA1V && o6c.shouldCaptureProactiveSignals) {
                        NCp nCp = (NCp) c48694NKw.A05.get();
                        FbUserSession fbUserSession = (FbUserSession) this.A02;
                        O6D o6d = (O6D) this.A03;
                        Context context = (Context) this.A01;
                        NE5 ne52 = (NE5) c0m4.get();
                        if (ne52.A0B) {
                            iA0A5 = ne52.A04;
                        } else {
                            iA0A5 = (int) C18N.A0A(C1DO.A09, ne52.A0C, 36591789927628951L);
                            ne52.A04 = iA0A5;
                            ne52.A0B = true;
                        }
                        List listUnmodifiableList = Collections.unmodifiableList(o6d._redirectChain);
                        C24750yX.A0C(listUnmodifiableList);
                        String str = o6d._htmlSourceUri;
                        String str2 = o6d._screenshotUri;
                        String str3 = o6d.trackingCodes;
                        if (!listUnmodifiableList.isEmpty() && str2 != null && str3 != null) {
                            File fileA0G = AnonymousClass001.A0G(str2);
                            File fileA0G2 = str != null ? AnonymousClass001.A0G(str) : null;
                            if (fileA0G.exists()) {
                                EZI ezi = new EZI(75);
                                SettableFuture settableFutureA00 = NCp.A00(nCp, fileA0G, str2);
                                C03G c03gA0x = AbstractC22352AkD.A0x();
                                if (fileA0G2 != null && fileA0G2.exists()) {
                                    c03gA0x.element = NCp.A00(nCp, fileA0G2, str);
                                }
                                String str4 = o6d.pageText;
                                String str5 = o6d.pageTitle;
                                Map mapUnmodifiableMap = Collections.unmodifiableMap(o6d._imagesSizes);
                                C24750yX.A0C(mapUnmodifiableMap);
                                List listA00 = C50194OGc.A00(mapUnmodifiableMap.entrySet(), 10);
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                Iterator it = listA00.iterator();
                                while (it.hasNext()) {
                                    Object key = AnonymousClass001.A13(it).getKey();
                                    if (key != null) {
                                        arrayListA0t.add(key);
                                    }
                                }
                                C273418w.A0E(nCp.A00).execute(new OG7(context, fbUserSession, ezi, settableFutureA00, fileA0G, fileA0G2, o6d._proactiveSignalType, o6d._organicChainLength, str4, str5, str3, AbstractC12100Xa.A0p(arrayListA0t, iA0A5), listUnmodifiableList, c03gA0x));
                            } else {
                                AbstractC44812L6r.A1T(fileA0G);
                                if (fileA0G2 != null) {
                                    AbstractC44812L6r.A1T(fileA0G2);
                                }
                            }
                        }
                    }
                    FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                    O6D o6d2 = (O6D) this.A03;
                    if (o6d2.originalUrl != null) {
                        C0M4 c0m42 = c48694NKw.A0D;
                        C18N.A0V(c0m42).markerStart(48889857);
                        C48133MuL c48133MuL = new C48133MuL();
                        if (o6d2.pageText != null && o6c.shouldCloakingSampleText) {
                            C48635NDn c48635NDn = (C48635NDn) c48694NKw.A09.get();
                            if (c48635NDn.A03) {
                                zA1V6 = c48635NDn.A02;
                            } else {
                                zA1V6 = C18N.A1V(C1DO.A09, c48635NDn.A06, 36310314948362481L);
                                c48635NDn.A02 = zA1V6;
                                c48635NDn.A03 = true;
                            }
                            if (zA1V6) {
                                String string = o6d2.pageText;
                                ListenableFuture listenableFutureA09 = C1E6.A09(C48121Mu6.A04);
                                if (AbstractC29281Ij.A0A(string)) {
                                    C18N.A0V(c0m42).markerPoint(48889857, "text_feature_empty");
                                } else {
                                    NE5 ne53 = (NE5) c0m4.get();
                                    if (ne53.A08) {
                                        iA0A4 = ne53.A01;
                                    } else {
                                        iA0A4 = (int) C18N.A0A(C1DO.A09, ne53.A0C, 36591789925662861L);
                                        ne53.A01 = iA0A4;
                                        ne53.A08 = true;
                                    }
                                    if (AbstractC22358AkJ.A06(string) > iA0A4) {
                                        string = string.subSequence(0, iA0A4).toString();
                                    }
                                    C48628NDc c48628NDc = (C48628NDc) c48694NKw.A02.get();
                                    SettableFuture settableFutureA0f = C18N.A0f();
                                    Object objA04 = C1C7.A04(fbUserSession2, 131258);
                                    SettableFuture settableFutureA002 = A00(c48628NDc.A03);
                                    O4T o4t = new O4T(1, objA04, settableFutureA0f, c48628NDc);
                                    C0M4 c0m43 = c48628NDc.A02;
                                    listenableFutureA09 = ECI.A0o(c0m43, new O4J(fbUserSession2, c48628NDc, string, 0), ECI.A0n(c0m43, o4t, settableFutureA002));
                                }
                                c48133MuL.A00 = listenableFutureA09;
                            }
                        }
                        if (o6d2.pageText != null && o6c.shouldPhishingSampleText) {
                            C48635NDn c48635NDn2 = (C48635NDn) c48694NKw.A09.get();
                            if (c48635NDn2.A05) {
                                zA1V4 = c48635NDn2.A04;
                            } else {
                                zA1V4 = C18N.A1V(C1DO.A09, c48635NDn2.A06, 36310314949411066L);
                                c48635NDn2.A04 = zA1V4;
                                c48635NDn2.A05 = true;
                            }
                            if (zA1V4) {
                                String string2 = o6d2.pageText;
                                NDH ndh = (NDH) c48694NKw.A08.get();
                                if (ndh.A01) {
                                    zA1V5 = ndh.A00;
                                } else {
                                    zA1V5 = C18N.A1V(C1DO.A09, ndh.A02, 36310314946134250L);
                                    ndh.A00 = zA1V5;
                                    ndh.A01 = true;
                                }
                                ListenableFuture listenableFutureA092 = C1E6.A09(C48121Mu6.A04);
                                if (AbstractC29281Ij.A0A(string2)) {
                                    C18N.A0V(c0m42).markerPoint(48889857, "text_feature_empty");
                                } else {
                                    NE5 ne54 = (NE5) c0m4.get();
                                    if (ne54.A0A) {
                                        iA0A3 = ne54.A03;
                                    } else {
                                        iA0A3 = (int) C18N.A0A(C1DO.A09, ne54.A0C, 36591789926580370L);
                                        ne54.A03 = iA0A3;
                                        ne54.A0A = true;
                                    }
                                    if (AbstractC22358AkJ.A06(string2) > iA0A3) {
                                        string2 = string2.subSequence(0, iA0A3).toString();
                                    }
                                    NDm nDm = (NDm) c48694NKw.A0B.get();
                                    SettableFuture settableFutureA0f2 = C18N.A0f();
                                    Object objA042 = C1C7.A04(fbUserSession2, 131258);
                                    SettableFuture settableFutureA003 = A00(nDm.A03);
                                    O4T o4t2 = new O4T(2, objA042, settableFutureA0f2, nDm);
                                    C0M4 c0m44 = nDm.A02;
                                    listenableFutureA092 = ECI.A0o(c0m44, new O47(fbUserSession2, nDm, string2, zA1V5), ECI.A0n(c0m44, o4t2, settableFutureA003));
                                }
                                c48133MuL.A01 = listenableFutureA092;
                            }
                        }
                        if (o6c.shouldCloakingSampleImages || o6c.shouldPhishingSampleImages) {
                            NE5 ne55 = (NE5) c0m4.get();
                            if (ne55.A07) {
                                iA0A = ne55.A00;
                            } else {
                                iA0A = (int) C18N.A0A(C1DO.A09, ne55.A0C, 36591789923172488L);
                                ne55.A00 = iA0A;
                                ne55.A07 = true;
                            }
                            NE5 ne56 = (NE5) c0m4.get();
                            if (ne56.A09) {
                                iA0A2 = ne56.A02;
                            } else {
                                iA0A2 = (int) C18N.A0A(C1DO.A09, ne56.A0C, 36591789927104661L);
                                ne56.A02 = iA0A2;
                                ne56.A09 = true;
                            }
                            int iMax = Math.max(iA0A, iA0A2);
                            Set setUnmodifiableSet = Collections.unmodifiableSet(o6d2._imagesUrl);
                            C24750yX.A0C(setUnmodifiableSet);
                            Map mapUnmodifiableMap2 = Collections.unmodifiableMap(o6d2._imagesSizes);
                            C24750yX.A0C(mapUnmodifiableMap2);
                            ArrayList arrayListA0v = AnonymousClass001.A0v(setUnmodifiableSet);
                            HashMap mapA0w = AnonymousClass001.A0w();
                            Iterator it2 = arrayListA0v.iterator();
                            while (true) {
                                int i2 = 0;
                                if (it2.hasNext()) {
                                    Object next = it2.next();
                                    mapA0w.put(next, mapUnmodifiableMap2.get(next) != null ? Integer.valueOf(((int) ((O6B) mapUnmodifiableMap2.get(next)).width) * ((int) ((O6B) mapUnmodifiableMap2.get(next)).height)) : 0);
                                } else {
                                    ArrayList arrayListA0v2 = AnonymousClass001.A0v(mapA0w.entrySet());
                                    Collections.sort(arrayListA0v2, new C50194OGc(9));
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    Iterator it3 = arrayListA0v2.iterator();
                                    while (it3.hasNext()) {
                                        arrayListA0t2.add(AnonymousClass001.A13(it3).getKey());
                                    }
                                    ImmutableList.Builder builder = ImmutableList.builder();
                                    Iterator it4 = arrayListA0t2.iterator();
                                    while (it4.hasNext()) {
                                        String strA0h = AnonymousClass001.A0h(it4);
                                        if (i2 < iMax) {
                                            try {
                                                Uri uriA04 = C0C4.A04(strA0h);
                                                if (uriA04 != null) {
                                                    builder.add((Object) uriA04);
                                                    i2++;
                                                }
                                            } catch (Exception unused) {
                                            }
                                        } else {
                                            ImmutableList immutableListBuild = builder.build();
                                            C0M4 c0m45 = c48694NKw.A03;
                                            nGlA0C = AbstractC44810L6p.A0C(c0m45);
                                            if (nGlA0C.A0L) {
                                                zA1V2 = C18N.A1V(C1DO.A09, nGlA0C.A0S, 2342153324160680172L);
                                                nGlA0C.A0K = zA1V2;
                                                nGlA0C.A0L = true;
                                            } else {
                                                zA1V2 = nGlA0C.A0K;
                                            }
                                            if (zA1V2) {
                                                immutableListA01 = null;
                                            } else {
                                                immutableListA01 = C48694NKw.A01(c48694NKw, immutableListBuild, AbstractC44810L6p.A0C(c0m45).A00(), AbstractC44810L6p.A0C(c0m45).A00(), iA0A);
                                                ListenableFuture listenableFutureA093 = C1E6.A09(Collections.emptyList());
                                                if (immutableListA01 != null && !immutableListA01.isEmpty()) {
                                                    NE1 ne1 = (NE1) c48694NKw.A00.get();
                                                    Object obj4 = c48694NKw.A0A.get();
                                                    SettableFuture settableFutureA0f3 = C18N.A0f();
                                                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession2, 131258);
                                                    SettableFuture settableFutureA004 = A00(ne1.A08);
                                                    O4T o4t3 = new O4T(0, c29931LmA0L, settableFutureA0f3, ne1);
                                                    C0M4 c0m46 = ne1.A06;
                                                    listenableFutureA093 = ECI.A0n(c0m46, new KJF(0, fbUserSession2, immutableListA01, ne1, obj4), ECI.A0n(c0m46, o4t3, settableFutureA004));
                                                }
                                                c48133MuL.A04 = listenableFutureA093;
                                            }
                                            nGlA0C2 = AbstractC44810L6p.A0C(c0m45);
                                            if (nGlA0C2.A0N) {
                                                zA1V3 = C18N.A1V(C1DO.A09, nGlA0C2.A0S, 36310314949279993L);
                                                nGlA0C2.A0M = zA1V3;
                                                nGlA0C2.A0N = true;
                                            } else {
                                                zA1V3 = nGlA0C2.A0M;
                                            }
                                            if (zA1V3) {
                                                ImmutableList immutableListCopyOf = (immutableListA01 != null && AbstractC44810L6p.A0C(c0m45).A02() == AbstractC44810L6p.A0C(c0m45).A01() && AbstractC44810L6p.A0C(c0m45).A02() == AbstractC44810L6p.A0C(c0m45).A00()) ? ImmutableList.copyOf((Collection) immutableListA01.subList(0, Math.min(iA0A2, immutableListA01.size()))) : C48694NKw.A01(c48694NKw, immutableListBuild, AbstractC44810L6p.A0C(c0m45).A02(), AbstractC44810L6p.A0C(c0m45).A01(), iA0A2);
                                                ListenableFuture listenableFutureA094 = C1E6.A09(Collections.emptyList());
                                                if (immutableListCopyOf != null && !immutableListCopyOf.isEmpty()) {
                                                    C48194Mvi c48194Mvi = (C48194Mvi) c48694NKw.A0C.get();
                                                    Object obj5 = c48694NKw.A0A.get();
                                                    SettableFuture settableFutureA0f4 = C18N.A0f();
                                                    C29931Lm c29931LmA0L2 = AbstractC93734aB.A0L(fbUserSession2, 131258);
                                                    SettableFuture settableFutureA005 = A00(c48194Mvi.A07);
                                                    O4T o4t4 = new O4T(3, c29931LmA0L2, settableFutureA0f4, c48194Mvi);
                                                    C0M4 c0m47 = c48194Mvi.A05;
                                                    listenableFutureA094 = ECI.A0n(c0m47, new KJF(1, fbUserSession2, immutableListCopyOf, c48194Mvi, obj5), ECI.A0n(c0m47, o4t4, settableFutureA005));
                                                }
                                                c48133MuL.A02 = listenableFutureA094;
                                            }
                                        }
                                    }
                                    ImmutableList immutableListBuild2 = builder.build();
                                    C0M4 c0m452 = c48694NKw.A03;
                                    nGlA0C = AbstractC44810L6p.A0C(c0m452);
                                    if (nGlA0C.A0L) {
                                    }
                                    if (zA1V2) {
                                    }
                                    nGlA0C2 = AbstractC44810L6p.A0C(c0m452);
                                    if (nGlA0C2.A0N) {
                                    }
                                    if (zA1V3) {
                                    }
                                }
                            }
                        }
                        C0M4 c0m48 = c48694NKw.A0A;
                        C1RC c1rcA01 = C1E6.A05(c48133MuL.A04, c48133MuL.A00).A01(new LAp(c48133MuL, 9), C18N.A14(c0m48));
                        C1E6.A05(c1rcA01).A00(new OGH(o6d2, c48694NKw, c1rcA01), C18N.A14(c0m48));
                        break;
                    }
                    break;
                case 3:
                    InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                    if (interfaceC50532OXf == null || (objBAr = interfaceC50532OXf.BAr()) == null) {
                        c0ve = (C0VE) this.A03;
                        c0um = new C0UM("GraphQL result or result.getResult cannot be null");
                    } else {
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x((HT4) ((C0Zz) objBAr), C45927LmZ.class, -946592976, -978568932);
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        HashSet hashSetA0x2 = AnonymousClass001.A0x();
                        Set set = (Set) this.A01;
                        boolean zContains = false;
                        boolean zA1R = AbstractC93754aD.A1R(set.size());
                        Iterator<E> it5 = immutableListA0x.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                try {
                                    HT4 ht4 = (HT4) ((InterfaceC10710Ra) it5.next());
                                    String strA0t2 = ((HT4) ((InterfaceC17350kG) AbstractC165607oQ.A0H(ht4, C45929Lmb.class, -844099818, -1378102646))).A0t(106079);
                                    String strA1J = AbstractC36435HSq.A1J((InterfaceC17350kG) AbstractC165607oQ.A0H(ht4, C45929Lmb.class, -844099818, -1378102646));
                                    if (strA0t2 != null && strA1J != null) {
                                        zContains = ((Set) this.A02).contains(strA1J);
                                        C0U3 c0u3A00 = C0U3.A00(strA1J);
                                        C11310Tu c11310Tu = new C11310Tu(c0u3A00, new String(Base64.decode(strA0t2, 8), "UTF-8"));
                                        hashSetA0x2.add(c11310Tu);
                                        if (set.contains(c0u3A00)) {
                                            hashSetA0x.add(c11310Tu);
                                        }
                                    }
                                } catch (UnsupportedEncodingException | IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
                                    if (!zContains) {
                                        continue;
                                    } else if (zA1R) {
                                        c0ve = (C0VE) this.A03;
                                        c0um = new C11300Ts("Unable to parse public key", e);
                                    }
                                }
                            } else if (immutableListA0x.isEmpty() || !hashSetA0x2.isEmpty()) {
                                ((C0VE) this.A03).onSuccess(hashSetA0x);
                                break;
                            } else {
                                c0ve = (C0VE) this.A03;
                                c0um = new C0TJ("The server responded with a non-zero length list containing no parseable keysIDs");
                            }
                        }
                    }
                    c0ve.onFailure(c0um);
                    break;
                case 4:
                    AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                    if (abstractC1519679d != null) {
                        MkBotThreadBanner mkBotThreadBanner = (MkBotThreadBanner) this.A03;
                        Object obj6 = this.A01;
                        Object obj7 = this.A00;
                        HT4 ht42 = (HT4) abstractC1519679d.A03;
                        if (ht42 != null && (ht4A0J = C18N.A0J(ht42, C45631LhR.class, 1026442562, -1052058325)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C45630LhQ.class, -1214132901, 1104101513)) != null && ht4A0J2.A0q() != null && (ht4A0J3 = C18N.A0J(ht4A0J2, C45629LhP.class, 954925063, 1305323713)) != null && ht4A0J3.A0k() != null && ht4A0J2.A0t(1583504483) != null) {
                            String strValueOf = String.valueOf(ht4A0J2.A0q());
                            ECF.A1Y(strValueOf);
                            HT4 ht4A0J5 = C18N.A0J(ht4A0J2, C45629LhP.class, 954925063, 1305323713);
                            ((LC1) this.A02).A01(new C6YA(new ViewOnClickListenerC48803NbG(2, obj7, obj6, mkBotThreadBanner, ht4A0J2), null, null, null, null, null, null, "ls://circleicon?icon=app-messenger-kids&iconColor=green&circleColor=white", ht4A0J5 != null ? ht4A0J5.A0k() : null, strValueOf, null, null, 0, false));
                            C47983MrY c47983MrY = (C47983MrY) C273418w.A0D(mkBotThreadBanner.A03);
                            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c47983MrY.A00), "mk_client_event"), 151);
                            c56332fOA0I.A00.isSampled();
                            c56332fOA0I.A0C("event_type", "impression");
                            c56332fOA0I.A0C("event_label", "bot_thread_banner");
                            C24750yX.A0G(C273418w.A0D(c47983MrY.A01), 2);
                            c56332fOA0I.Beo();
                            break;
                        }
                    }
                    break;
                case 5:
                    OperationResult operationResult = (OperationResult) obj;
                    if (operationResult.success) {
                        C46335Lwv c46335Lwv = (C46335Lwv) this.A00;
                        c46335Lwv.A09.A06((PaymentsFlowStep) this.A02, c46335Lwv.A00, c46335Lwv.A01);
                        if (!AbstractC29281Ij.A0A(operationResult.resultDataString)) {
                            c46335Lwv.A0C.A00(operationResult.resultDataString);
                        }
                        OYj oYj = (OYj) this.A03;
                        NDI ndi = (NDI) c46335Lwv.A05.get();
                        C0M4 c0m49 = ndi.A01;
                        String string3 = AbstractC44810L6p.A05(c0m49).getString(2132022663);
                        ECF.A1Y(string3);
                        Context contextA05 = AbstractC44810L6p.A05(c0m49);
                        C46966MYl c46966MYl = (C46966MYl) ndi.A00.get();
                        String strA0f = C18O.A0f(contextA05, c46966MYl.A01(c46966MYl.A00()), 2132022692);
                        C2N6.A07(strA0f, "description");
                        BioPromptContent bioPromptContent = new BioPromptContent("", strA0f, string3);
                        LTU ltu = (LTU) oYj;
                        FragmentActivity activity = ltu.getActivity();
                        if (activity instanceof PaymentPinV2Activity) {
                            ((PaymentPinV2Activity) activity).A01 = true;
                        }
                        LTU.A04(bioPromptContent, ltu);
                        break;
                    } else {
                        onFailure(new ServiceException(operationResult));
                        break;
                    }
                case 6:
                    NxS nxS = (NxS) this.A00;
                    nxS.A0A.A02(MFC.A03, (P2pPaymentConfig) this.A01, (P2pPaymentData) this.A02);
                    C6UO c6uo = nxS.A0B;
                    MZp mZpA00 = NEc.A00(nxS.A03, "success");
                    mZpA00.A01(MLA.A0B);
                    c6uo.A06(mZpA00);
                    AbstractC48678NGv.A00(null, nxS.A04);
                    break;
                case 7:
                    AddPaymentCardResult addPaymentCardResult = (AddPaymentCardResult) obj;
                    C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                    c36443HSzA0Y.A02(this.A00);
                    c36443HSzA0Y.A03(addPaymentCardResult != null ? addPaymentCardResult.credentialId : null);
                    AbstractC44810L6p.A1H(AbstractC44810L6p.A0a(c36443HSzA0Y, addPaymentCardResult != null ? Boolean.valueOf(addPaymentCardResult.isMoneyTransferEnabled) : null, 2), (InterfaceC44543KyP) this.A03, this.A01);
                    break;
                case 8:
                    AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                    c47981MrW = (C47981MrW) this.A00;
                    if (abstractC1519679d2 != null && (obj2 = abstractC1519679d2.A03) != null) {
                        HT4 ht43 = (HT4) obj2;
                        if (ht43.A0O(C45898Lm4.class, 1425789366) != null && ((C45898Lm4) ht43.A0O(C45898Lm4.class, 1425789366)).A0w() != null && ((C45898Lm4) ht43.A0O(C45898Lm4.class, 1425789366)).A0w().A0L(263181668, C45824Lkm.class, -1274775927) != null && C18N.A0J(((C45898Lm4) ht43.A0O(C45898Lm4.class, 1425789366)).A0w(), C45824Lkm.class, 263181668, -1274775927).A0L(1904812937, C45905LmB.class, 750341124) != null && (c45905LmB = (C45905LmB) C18N.A0J(((C45898Lm4) ht43.A0O(C45898Lm4.class, 1425789366)).A0w(), C45824Lkm.class, 263181668, -1274775927).A0L(1904812937, C45905LmB.class, 750341124)) != null && c45905LmB.A0x() != null && !TextUtils.isEmpty(c45905LmB.A0x().A0m()) && !TextUtils.isEmpty(c45905LmB.A0x().A0l()) && !TextUtils.isEmpty(c45905LmB.A0x().A0t(1615086568))) {
                            c45905LmB.A0x().A0t(3373707);
                            PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = new PublicKeyCredentialUserEntity(c45905LmB.A0x().A0m().getBytes("UTF-8"), c45905LmB.A0x().A0l(), "", c45905LmB.A0x().A0t(1615086568));
                            if (c45905LmB.A0w() != null && !TextUtils.isEmpty(c45905LmB.A0w().A0m()) && !TextUtils.isEmpty(c45905LmB.A0w().A0l())) {
                                c45905LmB.A0w().A0t(3373707);
                                PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = new PublicKeyCredentialRpEntity(c45905LmB.A0w().A0m(), c45905LmB.A0w().A0l(), "");
                                AuthenticatorSelectionCriteria authenticatorSelectionCriteria = new AuthenticatorSelectionCriteria(Attachment.PLATFORM.toString(), null, null, null);
                                AbstractC165607oQ.A0x(c45905LmB, C45821Lkj.class, 2141560437, 1782841233);
                                if (AbstractC165607oQ.A0x(c45905LmB, C45821Lkj.class, 2141560437, 1782841233).size() > 0) {
                                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                    for (int i3 = 0; i3 < AbstractC165607oQ.A0x(c45905LmB, C45821Lkj.class, 2141560437, 1782841233).size(); i3++) {
                                        HT4 ht4A0G = AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(c45905LmB, C45821Lkj.class, 2141560437, 1782841233), i3);
                                        if (ht4A0G != null && ht4A0G.A0t(3575610) != null) {
                                            arrayListA0t3.add(new PublicKeyCredentialParameters(ht4A0G.A0t(3575610), ht4A0G.getIntValue(96668)));
                                        }
                                    }
                                    if (!TextUtils.isEmpty(c45905LmB.A0t(1402633315)) && (bytes = c45905LmB.A0t(1402633315).getBytes("UTF-8")) != null) {
                                        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = new PublicKeyCredentialCreationOptions(null, null, authenticatorSelectionCriteria, publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, null, Double.valueOf(c45905LmB.getIntValue(-1313911455)), null, AttestationConveyancePreference.NONE.toString(), null, arrayListA0t3, null, bytes);
                                        M8C m8c = (M8C) this.A03;
                                        Context context2 = (Context) this.A01;
                                        LGG lggA00 = LGF.A00();
                                        O2X o2x = new O2X();
                                        o2x.A00 = m8c;
                                        o2x.A01 = publicKeyCredentialCreationOptions;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lggA00.A01 = o2x;
                                        lggA00.A00 = 5407;
                                        anonymousClass416A00 = AbstractC63332tk.A00(m8c, lggA00.A01(), 0);
                                        Activity activityA00 = C47981MrW.A00(context2, c47981MrW);
                                        if (activityA00 != null) {
                                            anonymousClass416A00.A03(new C49907O3p(activityA00, c47981MrW, 1), C41O.A00);
                                            i = 2;
                                            anonymousClass416A00.A0A(new C49900O3c(c47981MrW, i));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                default:
                    AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                    c47981MrW = (C47981MrW) this.A00;
                    if (abstractC1519679d3 != null && (obj3 = abstractC1519679d3.A03) != null) {
                        HT4 ht44 = (HT4) obj3;
                        if (ht44.A0O(C45897Lm3.class, -1294666636) != null && ((C45897Lm3) ht44.A0O(C45897Lm3.class, -1294666636)).A0w() != null && ((C45897Lm3) ht44.A0O(C45897Lm3.class, -1294666636)).A0w().A0L(966311203, C45818Lkg.class, -739214103) != null && C18N.A0J(((C45897Lm3) ht44.A0O(C45897Lm3.class, -1294666636)).A0w(), C45818Lkg.class, 966311203, -739214103).A0L(1904812937, C45817Lkf.class, -1330707231) != null && (ht4A0J4 = C18N.A0J(C18N.A0J(((C45897Lm3) ht44.A0O(C45897Lm3.class, -1294666636)).A0w(), C45818Lkg.class, 966311203, -739214103), C45817Lkf.class, 1904812937, -1330707231)) != null && !TextUtils.isEmpty(ht4A0J4.A0t(1402633315)) && (bytes2 = ht4A0J4.A0t(1402633315).getBytes("UTF-8")) != null) {
                            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                            C4GG c4ggA0h = AbstractC93754aD.A0h(ht4A0J4, C45816Lke.class, 1555005190, 368141530);
                            while (c4ggA0h.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                                if (!TextUtils.isEmpty(ht4A0V.A0t(3575610)) && !TextUtils.isEmpty(ht4A0V.A0m())) {
                                    ht4A0V.A0t(3575610);
                                    ht4A0V.A0t(3355);
                                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                                    arrayListA0t5.add(Transport.INTERNAL);
                                    Parcelable.Creator creator = PublicKeyCredentialDescriptor.CREATOR;
                                    arrayListA0t4.add(new PublicKeyCredentialDescriptor(Base64.decode(ht4A0V.A0m(), 10), PublicKeyCredentialType.A01.toString(), arrayListA0t5));
                                }
                            }
                            if (!arrayListA0t4.isEmpty()) {
                                if (TextUtils.isEmpty(ht4A0J4.A0t(108712636))) {
                                    strA0t = null;
                                } else {
                                    ht4A0J4.A0t(108712636);
                                    strA0t = ht4A0J4.A0t(108712636);
                                }
                                if (!TextUtils.isEmpty(strA0t)) {
                                    C1ZW.A02(strA0t);
                                    PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = new PublicKeyCredentialRequestOptions();
                                    publicKeyCredentialRequestOptions.A00 = null;
                                    C1ZW.A02(bytes2);
                                    publicKeyCredentialRequestOptions.A09 = bytes2;
                                    publicKeyCredentialRequestOptions.A04 = null;
                                    C1ZW.A02(strA0t);
                                    publicKeyCredentialRequestOptions.A07 = strA0t;
                                    publicKeyCredentialRequestOptions.A08 = arrayListA0t4;
                                    publicKeyCredentialRequestOptions.A05 = null;
                                    publicKeyCredentialRequestOptions.A02 = null;
                                    publicKeyCredentialRequestOptions.A06 = null;
                                    publicKeyCredentialRequestOptions.A01 = null;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    M8C m8c2 = (M8C) this.A03;
                                    Context context3 = (Context) this.A01;
                                    LGG lggA002 = LGF.A00();
                                    O2Y o2y = new O2Y();
                                    o2y.A00 = m8c2;
                                    o2y.A01 = publicKeyCredentialRequestOptions;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lggA002.A01 = o2y;
                                    lggA002.A00 = 5408;
                                    anonymousClass416A00 = AbstractC63332tk.A00(m8c2, lggA002.A01(), 0);
                                    Activity activityA002 = C47981MrW.A00(context3, c47981MrW);
                                    if (activityA002 != null) {
                                        anonymousClass416A00.A03(new C49907O3p(activityA002, c47981MrW, 2), C41O.A00);
                                        i = 3;
                                        anonymousClass416A00.A0A(new C49900O3c(c47981MrW, i));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
            }
        } catch (UnsupportedEncodingException unused2) {
        }
    }
}
