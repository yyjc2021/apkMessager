package p000X;

import android.app.Activity;
import android.content.Context;
import android.preference.PreferenceGroup;
import android.widget.ArrayAdapter;
import com.facebook.android.instantexperiences.autofill.model.AddressAutofillData;
import com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData;
import com.facebook.android.instantexperiences.autofill.model.EmailAutofillData;
import com.facebook.android.instantexperiences.autofill.model.NameAutofillData;
import com.facebook.android.instantexperiences.autofill.model.TelephoneAutofillData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.ixt.playground.IXTContentTriggerTestUserActivity;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.store.StickerStoreFragment;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LGU implements C4LW {

    /* renamed from: $t */
    public final int f2707$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public LGU(int i, Object obj, Object obj2, Object obj3) {
        this.f2707$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x019f  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFailure(Throwable th) {
        ServiceException serviceExceptionA00;
        C6UO c6uo;
        MZp mZpA00;
        MLA mla;
        C41796Jnj c41796JnjA0N;
        String str;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int i;
        String str2;
        InterfaceC44543KyP interfaceC44543KyP;
        C44871L9k c44871L9kA0Z;
        Object obj;
        C41796Jnj c41796JnjA0N2;
        String message;
        switch (this.f2707$t) {
            case 0:
                C24750yX.A0G(th, 0);
                obj = this.A00;
                ((AbstractC62992t9) obj).setException(th);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C18960nH.A0H(C48687NKk.A02, "Failure fetching custom sampling GraphQL response", th);
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                C48687NKk c48687NKk = (C48687NKk) this.A02;
                abstractC62992t9.set(C48687NKk.A00(1.0d, false));
                C273418w.A0C(c48687NKk.A01).markerEnd(48899108, (short) 3);
                break;
            case 2:
                interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                c44871L9kA0Z = AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), C05A.A0E());
                AbstractC44810L6p.A1H(c44871L9kA0Z, interfaceC44543KyP, this.A00);
                break;
            case 3:
                ((OTV) this.A01).BwV((Exception) th, (List) this.A02, null);
                break;
            case 4:
                ((AbstractC62992t9) this.A01).setException(th);
                ((NiQ) this.A00).A02.remove(this.A02);
                break;
            case 6:
                NNZ nnz = (NNZ) this.A00;
                OZR.A00(nnz);
                AbstractC44810L6p.A0J(nnz.A04).A0M(EnumC46611MHt.A1i, th.getMessage(), nnz.A0G);
                break;
            case 7:
            case 8:
                C24750yX.A0G(th, 0);
                if (!(th instanceof ExecutionException)) {
                    if (!(th instanceof InterruptedException)) {
                        if (th instanceof TimeoutException) {
                            C18960nH.A0S("MsgCaaAccountsHelper", th, "Timed out when fetching Block store previously authenticated accounts");
                            c41796JnjA0N = AbstractC44810L6p.A0N(this.A02);
                            str = "timeout";
                        }
                        quickPerformanceLoggerA0C = C273418w.A0C(((NNI) this.A02).A0A);
                        i = 896612552;
                        str2 = "fetch_previously_authenticated_cloud_accounts_end";
                        quickPerformanceLoggerA0C.markerPoint(i, str2);
                        obj = this.A01;
                        ((AbstractC62992t9) obj).setException(th);
                        break;
                    } else {
                        C18960nH.A0G("MsgCaaAccountsHelper", "Interrupted when fetching Block store previously authenticated  accounts");
                        c41796JnjA0N = AbstractC44810L6p.A0N(this.A02);
                        str = "interrupted";
                    }
                } else {
                    C18960nH.A0G("MsgCaaAccountsHelper", "Failed to fetch Block store previously authenticated accounts");
                    c41796JnjA0N = AbstractC44810L6p.A0N(this.A02);
                    str = "fetch_failed";
                }
                c41796JnjA0N.A06("cloud_previously_authenticated_nonce", str);
                quickPerformanceLoggerA0C = C273418w.A0C(((NNI) this.A02).A0A);
                i = 896612552;
                str2 = "fetch_previously_authenticated_cloud_accounts_end";
                quickPerformanceLoggerA0C.markerPoint(i, str2);
                obj = this.A01;
                ((AbstractC62992t9) obj).setException(th);
            case 9:
            case 10:
                C24750yX.A0G(th, 0);
                if (!(th instanceof ExecutionException)) {
                    if (!(th instanceof InterruptedException)) {
                        if (!(th instanceof TimeoutException)) {
                            if (th instanceof Exception) {
                                c41796JnjA0N2 = AbstractC44810L6p.A0N(this.A02);
                                message = th.getMessage();
                                if (message == null) {
                                    message = "other_exception";
                                }
                            }
                            quickPerformanceLoggerA0C = C273418w.A0C(((NNI) this.A02).A0A);
                            i = 896612552;
                            str2 = "fetch_block_store_nonce_end";
                            quickPerformanceLoggerA0C.markerPoint(i, str2);
                            obj = this.A01;
                            ((AbstractC62992t9) obj).setException(th);
                            break;
                        } else {
                            C18960nH.A0S("MsgCaaAccountsHelper", th, "Timed out when fetching Block store nonce accounts");
                            c41796JnjA0N2 = AbstractC44810L6p.A0N(this.A02);
                            message = "timeout";
                        }
                    } else {
                        C18960nH.A0G("MsgCaaAccountsHelper", "Interrupted when fetching Block store nonce  accounts");
                        c41796JnjA0N2 = AbstractC44810L6p.A0N(this.A02);
                        message = "interrupted";
                    }
                } else {
                    C18960nH.A0G("MsgCaaAccountsHelper", "Failed to fetch Block store nonce accounts");
                    c41796JnjA0N2 = AbstractC44810L6p.A0N(this.A02);
                    message = "fetch_failed";
                }
                c41796JnjA0N2.A06("facebook_cloud_nonce", message);
                quickPerformanceLoggerA0C = C273418w.A0C(((NNI) this.A02).A0A);
                i = 896612552;
                str2 = "fetch_block_store_nonce_end";
                quickPerformanceLoggerA0C.markerPoint(i, str2);
                obj = this.A01;
                ((AbstractC62992t9) obj).setException(th);
            case 11:
                interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                c44871L9kA0Z = C44871L9k.A01;
                AbstractC44810L6p.A1H(c44871L9kA0Z, interfaceC44543KyP, this.A00);
                break;
            case 12:
                serviceExceptionA00 = ServiceException.A00(th);
                c6uo = ((NvZ) this.A00).A06;
                mZpA00 = NEc.A00((N2Z) this.A02, "fail");
                mla = MLA.A0A;
                mZpA00.A01(mla);
                mZpA00.A00.A0E("error_message", serviceExceptionA00.getCause() != null ? null : serviceExceptionA00.getCause().toString());
                mZpA00.A00.A0E(TraceFieldType.ErrorCode, serviceExceptionA00.errorCode.toString());
                c6uo.A06(mZpA00);
                break;
            case 13:
                serviceExceptionA00 = ServiceException.A00(th);
                c6uo = ((NvZ) this.A00).A06;
                mZpA00 = NEc.A00((N2Z) this.A02, "fail");
                mla = MLA.A05;
                mZpA00.A01(mla);
                mZpA00.A00.A0E("error_message", serviceExceptionA00.getCause() != null ? null : serviceExceptionA00.getCause().toString());
                mZpA00.A00.A0E(TraceFieldType.ErrorCode, serviceExceptionA00.errorCode.toString());
                c6uo.A06(mZpA00);
                break;
            case 14:
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = ((NxS) this.A00).A05;
                AbstractC93764aE.A13(fbUserSession, context, th);
                AbstractC48732NOf.A01(context, fbUserSession, AbstractC48732NOf.A00, th);
                break;
            case 15:
                AbstractC48732NOf.A04((FbUserSession) this.A02, ServiceException.A00(th), (Context) this.A01);
                break;
            case 16:
                C24750yX.A0G(th, 0);
                ((MYP) this.A00).A01(th);
                break;
            case 17:
                C24750yX.A0G(th, 0);
                ((ECD) this.A01).AH8(th);
                break;
            case 18:
                ArrayAdapter arrayAdapter = (ArrayAdapter) this.A01;
                StickerPack stickerPack = (StickerPack) this.A02;
                arrayAdapter.add(stickerPack);
                StickerCapabilities stickerCapabilities = stickerPack.A06;
                StickerStoreFragment stickerStoreFragment = (StickerStoreFragment) this.A00;
                (stickerCapabilities.A01((EnumC147146tj) stickerStoreFragment.A0F.get()) ? stickerStoreFragment.A0G : stickerStoreFragment.A0H).put(stickerPack.A0B, stickerPack);
                C125865w9 c125865w9 = stickerStoreFragment.A0A;
                GD1 gd1 = new GD1(AbstractC93744aC.A05(stickerStoreFragment));
                gd1.A05 = AbstractC22360AkL.A0q(stickerStoreFragment.requireContext());
                gd1.A00(2132023194);
                GRP.A01(gd1, c125865w9);
                C18960nH.A05(StickerStoreFragment.class, "Deleting downloaded sticker pack failed", th);
                C18N.A0I(stickerStoreFragment.A0P).softReport(StickerStoreFragment.class.getName(), "Deleting downloaded sticker pack failed", th);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:1042:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:1050:0x04fe  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        C6UO c6uo;
        MZp mZpA00;
        MLA mla;
        Throwable thA0P;
        Object obj2;
        int intValue;
        C9ZA c9za;
        String str;
        boolean zHasFieldValue;
        C0M4 c0m4;
        QuickPerformanceLogger quickPerformanceLoggerA0W;
        String str2;
        C45526LfO c45526LfOA0w;
        C45526LfO c45526LfOA0w2;
        C45526LfO c45526LfOA0w3;
        C45866LlV c45866LlV;
        C45526LfO c45526LfOA0w4;
        Object obj3;
        StringBuilder sbA0o;
        Object obj4;
        Object obj5;
        Object objA0u;
        C45718Liy c45718Liy;
        C45717Lix c45717Lix;
        C45716Liw c45716Liw;
        Object obj6;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA0c;
        Object obj7;
        switch (this.f2707$t) {
            case 0:
                Map map = (Map) obj;
                C24750yX.A0G(map, 0);
                C46789MPv c46789MPv = ((MTH) this.A02).A01;
                Map map2 = (Map) this.A01;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                HashMap mapA0w = AnonymousClass001.A0w();
                Iterator it = C18N.A0y(NameAutofillData.A00).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    List listA0y = AbstractC44810L6p.A0y(next, map2);
                    if (listA0y == null) {
                        listA0y = C17700kr.A00;
                    }
                    if (!listA0y.isEmpty() && (obj5 = listA0y.get(0)) != null) {
                        mapA0w.put(next, obj5);
                    }
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                if (!mapA0w.isEmpty()) {
                    NameAutofillData nameAutofillData = new NameAutofillData();
                    nameAutofillData.A00 = mapA0w;
                    arrayListA0t2.add(nameAutofillData);
                }
                arrayListA0t.addAll(arrayListA0t2);
                HashMap mapA0w2 = AnonymousClass001.A0w();
                Iterator it2 = C18N.A0y(TelephoneAutofillData.A01).iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    List listA0y2 = AbstractC44810L6p.A0y(next2, map2);
                    if (listA0y2 == null) {
                        listA0y2 = C17700kr.A00;
                    }
                    if (!listA0y2.isEmpty() && (obj4 = listA0y2.get(0)) != null) {
                        mapA0w2.put(next2, obj4);
                    }
                }
                String strA17 = AbstractC93734aB.A17("tel", mapA0w2);
                if (strA17 == null) {
                    String strA172 = AbstractC93734aB.A17("tel-country-code", mapA0w2);
                    if (strA172 == null) {
                        sbA0o = AnonymousClass001.A0k();
                    } else {
                        String strA02 = AbstractC22352AkD.A0y("0*").A02(strA172, "");
                        if (strA02.length() != 0 && !C24750yX.A0W("+", 1, strA02)) {
                            strA02 = AbstractC10760Rg.A0N(strA02, '+');
                        }
                        sbA0o = AnonymousClass001.A0o(strA02);
                    }
                    String strA173 = AbstractC93734aB.A17("tel-national", mapA0w2);
                    if (strA173 == null) {
                        String strA174 = AbstractC93734aB.A17("tel-area-code", mapA0w2);
                        strA173 = AbstractC93734aB.A17("tel-local", mapA0w2);
                        if (strA174 == null || strA173 == null) {
                            String strA175 = AbstractC93734aB.A17("tel-local-prefix", mapA0w2);
                            strA173 = AbstractC93734aB.A17("tel-local-suffix", mapA0w2);
                            if (strA174 != null && strA175 != null && strA173 != null) {
                                sbA0o.append(strA174);
                                sbA0o.append(strA175);
                            }
                            strA17 = C24750yX.A03(sbA0o);
                        } else {
                            sbA0o.append(strA174);
                        }
                        sbA0o.append(strA173);
                        strA17 = C24750yX.A03(sbA0o);
                    } else {
                        sbA0o.append(strA173);
                        strA17 = C24750yX.A03(sbA0o);
                    }
                }
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                PhoneNumberUtil phoneNumberUtil = PhoneNumberUtil.getInstance(c46789MPv.A00);
                C24750yX.A0C(phoneNumberUtil);
                String str3 = c46789MPv.A01;
                C24750yX.A0G(str3, 3);
                if (strA17.length() != 0) {
                    try {
                        Phonenumber$PhoneNumber phonenumber$PhoneNumber = phoneNumberUtil.parse(strA17, str3);
                        HashMap mapA0w3 = AnonymousClass001.A0w();
                        String str4 = phoneNumberUtil.format(phonenumber$PhoneNumber, PhoneNumberUtil.PhoneNumberFormat.E164);
                        String strValueOf = String.valueOf(phonenumber$PhoneNumber.nationalNumber_);
                        mapA0w3.put("tel", str4);
                        mapA0w3.put("tel-country-code", String.valueOf(phonenumber$PhoneNumber.countryCode_));
                        mapA0w3.put("tel-national", strValueOf);
                        if (!(!str3.equals(phoneNumberUtil.data.getRegionCodeForCountryCallingCode(phonenumber$PhoneNumber.countryCode_)))) {
                            str4 = strValueOf;
                        }
                        TelephoneAutofillData telephoneAutofillData = new TelephoneAutofillData();
                        ((BrowserExtensionsAutofillData) telephoneAutofillData).A00 = mapA0w3;
                        telephoneAutofillData.A00 = str4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t3.add(telephoneAutofillData);
                    } catch (NumberParseException unused) {
                    }
                }
                arrayListA0t.addAll(arrayListA0t3);
                HashMap mapA0w4 = AnonymousClass001.A0w();
                Iterator it3 = C18N.A0y(AddressAutofillData.A00).iterator();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    List listA0y3 = AbstractC44810L6p.A0y(next3, map2);
                    if (listA0y3 == null) {
                        listA0y3 = C17700kr.A00;
                    }
                    if (!listA0y3.isEmpty() && (obj3 = listA0y3.get(0)) != null) {
                        mapA0w4.put(next3, obj3);
                    }
                }
                String strA176 = AbstractC93734aB.A17("address-line1", mapA0w4);
                Object obj8 = mapA0w4.get("street-address");
                if (strA176 != null) {
                    StringBuilder sbA0o2 = AnonymousClass001.A0o(strA176);
                    String strA177 = AbstractC93734aB.A17("address-line2", mapA0w4);
                    if (strA177 != null && strA177.length() != 0) {
                        if (sbA0o2.length() > 0) {
                            sbA0o2.append(" ");
                        }
                        sbA0o2.append(strA177);
                    }
                    String strA178 = AbstractC93734aB.A17("address-line3", mapA0w4);
                    if (strA178 != null && strA178.length() != 0) {
                        if (sbA0o2.length() > 0) {
                            sbA0o2.append(" ");
                        }
                        sbA0o2.append(strA178);
                    }
                    AbstractC93744aC.A1M(sbA0o2, "street-address", mapA0w4);
                } else if (obj8 != null) {
                    mapA0w4.put("address-line1", obj8);
                    mapA0w4.remove("address-line2");
                    mapA0w4.remove("address-line3");
                }
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                if (!mapA0w4.isEmpty()) {
                    AddressAutofillData addressAutofillData = new AddressAutofillData();
                    addressAutofillData.A00 = mapA0w4;
                    arrayListA0t4.add(addressAutofillData);
                }
                arrayListA0t.addAll(arrayListA0t4);
                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                Iterator it4 = C18N.A0y(EmailAutofillData.A00).iterator();
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    List listA0y4 = AbstractC44810L6p.A0y(next4, map2);
                    if (listA0y4 != null) {
                        for (Object obj9 : listA0y4) {
                            C18P.A1I(next4, obj9);
                            EmailAutofillData emailAutofillData = new EmailAutofillData();
                            emailAutofillData.A00.put(next4, obj9);
                            arrayListA0t5.add(emailAutofillData);
                        }
                    }
                }
                arrayListA0t.addAll(arrayListA0t5);
                ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                Iterator it5 = arrayListA0t.iterator();
                while (it5.hasNext()) {
                    BrowserExtensionsAutofillData browserExtensionsAutofillData = (BrowserExtensionsAutofillData) it5.next();
                    ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                    Collection collection = (Collection) map.get(browserExtensionsAutofillData instanceof TelephoneAutofillData ? "telephone-autofill-data" : browserExtensionsAutofillData instanceof NameAutofillData ? "name-autofill-data" : browserExtensionsAutofillData instanceof EmailAutofillData ? "email-autofill-data" : "address-autofill-data");
                    if (collection != null) {
                        arrayListA0t7.addAll(collection);
                    }
                    if (!(arrayListA0t7 instanceof Collection) || !arrayListA0t7.isEmpty()) {
                        Iterator it6 = arrayListA0t7.iterator();
                        while (it6.hasNext()) {
                            if (browserExtensionsAutofillData.A06((BrowserExtensionsAutofillData) it6.next())) {
                                break;
                            }
                        }
                    }
                    if (!arrayListA0t7.contains(browserExtensionsAutofillData)) {
                        AbstractC22359AkK.A1T(browserExtensionsAutofillData, arrayListA0t6);
                    }
                }
                ECF.A1Z(this.A00, arrayListA0t6);
                return;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                boolean booleanValue = false;
                if (abstractC1519679d == null || (c45866LlV = (C45866LlV) abstractC1519679d.A03) == null || (c45526LfOA0w4 = c45866LlV.A0w()) == null) {
                    zHasFieldValue = false;
                    if (abstractC1519679d != null) {
                    }
                    double doubleValue = 1.0d;
                    if (zHasFieldValue) {
                        c0m4 = ((C48687NKk) this.A02).A01.A00;
                        quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                        str2 = "no_result";
                    } else {
                        C45866LlV c45866LlV2 = (C45866LlV) abstractC1519679d.A03;
                        if (c45866LlV2 != null && (c45526LfOA0w = c45866LlV2.A0w()) != null) {
                            doubleValue = c45526LfOA0w.getDoubleValue(625024919);
                        }
                        c0m4 = ((C48687NKk) this.A02).A01.A00;
                        quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                        str2 = "has_result";
                    }
                    quickPerformanceLoggerA0W.markerPoint(48899108, str2);
                    C18N.A0W(c0m4).markerEnd(48899108, (short) 2);
                    ((AbstractC62992t9) this.A00).set(C48687NKk.A00(doubleValue, booleanValue));
                    return;
                }
                zHasFieldValue = c45526LfOA0w4.hasFieldValue(625024919);
                C45866LlV c45866LlV3 = (C45866LlV) abstractC1519679d.A03;
                if (c45866LlV3 != null && (c45526LfOA0w2 = c45866LlV3.A0w()) != null && c45526LfOA0w2.hasFieldValue(2068637486) && (c45526LfOA0w3 = c45866LlV3.A0w()) != null) {
                    booleanValue = c45526LfOA0w3.getBooleanValue(2068637486);
                }
                double doubleValue2 = 1.0d;
                if (zHasFieldValue) {
                }
                quickPerformanceLoggerA0W.markerPoint(48899108, str2);
                C18N.A0W(c0m4).markerEnd(48899108, (short) 2);
                ((AbstractC62992t9) this.A00).set(C48687NKk.A00(doubleValue2, booleanValue));
                return;
            case 2:
                Map map3 = (Map) obj;
                if (map3 != null) {
                    C44980LFs c44980LFs = (C44980LFs) this.A02;
                    Iterator itA12 = AnonymousClass001.A12(map3);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        ((C44984LFy) C273418w.A0D(c44980LFs.A01)).A04(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                    }
                }
                AbstractC44810L6p.A1H(AbstractC44812L6r.A0x(map3), (InterfaceC44543KyP) this.A01, this.A00);
                return;
            case 3:
                ((OTV) this.A01).BwV(null, (List) this.A02, (Map) obj);
                return;
            case 4:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (obj2 = abstractC1519679d2.A03) == null) {
                    thA0P = AnonymousClass001.A0P("server response is null");
                } else {
                    HT4 ht4A0J = C18N.A0J((HT4) obj2, C45529LfR.class, 1290476773, 301758099);
                    if (ht4A0J == null) {
                        thA0P = AnonymousClass001.A0P("Server returns empty manifest.");
                    } else {
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, C45528LfQ.class, -1068799382, 1670636976);
                        int size = immutableListA0x.size();
                        Set set = (Set) this.A02;
                        if (size == set.size()) {
                            HashMap map4 = new HashMap(set.size());
                            Iterator<E> it7 = immutableListA0x.iterator();
                            while (it7.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(it7);
                                String strA0l = ht4A0V.A0l();
                                if (strA0l == null) {
                                    thA0P = AnonymousClass001.A0P("NMLML model name is null.");
                                } else {
                                    VersionedCapability versionedCapabilityFromServerValue = VersionedCapability.fromServerValue(strA0l);
                                    if (versionedCapabilityFromServerValue == null) {
                                        thA0P = AbstractC44812L6r.A0z(strA0l, "cannot create VersionedCapability out of server NMLML model name: %s");
                                    } else if (!set.contains(versionedCapabilityFromServerValue)) {
                                        thA0P = AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("client does not request a capability that server sends. requested capabilities: %s but received %s", set, versionedCapabilityFromServerValue));
                                    } else if (!ht4A0V.hasFieldValue(351608024) || (intValue = ht4A0V.getIntValue(351608024)) == -1) {
                                        thA0P = AbstractC44812L6r.A0z(versionedCapabilityFromServerValue.toServerValue(), "Version is not valid for %s");
                                    } else {
                                        ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4A0V, C45527LfP.class, -1408207997, -308866877);
                                        try {
                                            ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                                            Iterator<E> it8 = immutableListA0x2.iterator();
                                            while (it8.hasNext()) {
                                                HT4 ht4A0K = AbstractC165647oU.A0K(AbstractC93734aB.A0V(it8), C45532LfU.class, -224170649, 256633444);
                                                String strA0l2 = ht4A0K.A0l();
                                                if (strA0l2 == null) {
                                                    throw AbstractC44812L6r.A0z(versionedCapabilityFromServerValue.name(), "Asset name is not set for %s");
                                                }
                                                String strA0m = ht4A0K.A0m();
                                                if (strA0m == null) {
                                                    throw AbstractC44812L6r.A0z(strA0l2, "Asset id is null for %s");
                                                }
                                                String strA0t = ht4A0K.A0L(-450004177, C45531LfT.class, 358774898) != null ? C18N.A0J(ht4A0K, C45531LfT.class, -450004177, 358774898).A0t(-1316467858) : "";
                                                String strA0o = ht4A0K.A0o();
                                                if (strA0o != null) {
                                                    MIP mip = MIP.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                    ARRequestAsset.CompressionMethod compressionMethodFromString = ARRequestAsset.CompressionMethod.fromString(ht4A0K.A0h(mip, -2051744141) != null ? ht4A0K.A0h(mip, -2051744141).toString() : ARRequestAsset.CompressionMethod.NONE.toString());
                                                    Object obj10 = AbstractC47561MkR.A01.get(AbstractC93754aD.A0t(strA0l2));
                                                    if (obj10 == null) {
                                                        C18960nH.A0P("ARModelMetadataNMLMLUnifiedDownloader", "graphQLModelAssetType is null, file name: %s", strA0t);
                                                        c9za = null;
                                                    } else {
                                                        c9za = (C9ZA) AbstractC47561MkR.A00.get(obj10);
                                                        if (c9za == null) {
                                                            C18960nH.A0P("ARModelMetadataNMLMLUnifiedDownloader", "Could not convert GraphQL model asset type: %s", obj10);
                                                        }
                                                    }
                                                    if (Platform.stringIsNullOrEmpty(strA0t) && c9za == null) {
                                                        throw AbstractC44812L6r.A0z(strA0o, "File name and model asset type are both null. Invalid model metadata. Model uri: %s");
                                                    }
                                                    arrayListA0t8.add(new ARRequestAsset(ARAssetType.SUPPORT, compressionMethodFromString, null, null, c9za, null, versionedCapabilityFromServerValue, C0RG.A00, strA0m, null, strA0t, strA0t, strA0o, ht4A0K.A0t(1152095023), null, ht4A0K.A0t(2146135736), null, null, null, intValue, ht4A0K.getIntValue(1681295657), 0L, false, false, false));
                                                }
                                            }
                                            map4.put(versionedCapabilityFromServerValue, arrayListA0t8);
                                        } catch (IllegalStateException e) {
                                            onFailure(e);
                                            return;
                                        }
                                    }
                                }
                            }
                            ECF.A1Z(this.A01, map4);
                            return;
                        }
                        thA0P = AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("# of capabilities requested and received are different. requested: %s, received: %s", set, immutableListA0x));
                    }
                }
                onFailure(thA0P);
                return;
            case 5:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (obj7 = abstractC1519679d3.A03) == null) {
                    return;
                }
                HT4 ht4 = (HT4) obj7;
                if (ht4.A0L(3480, C45607Lgo.class, 2141974770) == null || C18N.A0J(ht4, C45607Lgo.class, 3480, 2141974770).A0N(C45606Lgn.class, 1466853762) == null || ((HT4) C18N.A0J(ht4, C45607Lgo.class, 3480, 2141974770).A0N(C45606Lgn.class, 1466853762)).A0E("test_users", C45605Lgm.class, -334974147) == null) {
                    return;
                }
                C4GG it9 = ((HT4) C18N.A0J(ht4, C45607Lgo.class, 3480, 2141974770).A0N(C45606Lgn.class, 1466853762)).A0E("test_users", C45605Lgm.class, -334974147).list.iterator();
                while (it9.hasNext()) {
                    HT4 ht4A0V2 = AbstractC93734aB.A0V(it9);
                    if (ht4A0V2.A0m() != null) {
                        FbUserSession fbUserSession = ((IXTContentTriggerTestUserActivity) this.A00).A00;
                        AnonymousClass066.A00(fbUserSession);
                        Context context = (Context) this.A01;
                        String strA0Z = AbstractC10760Rg.A0Z("Report ", ht4A0V2.A0l());
                        String strA0m2 = ht4A0V2.A0m();
                        LIW liw = new LIW(context);
                        liw.A01 = fbUserSession;
                        liw.A02 = AbstractC22352AkD.A0J(context, 131706);
                        liw.A00 = context;
                        liw.setTitle(strA0Z);
                        liw.setOnPreferenceClickListener(new C48766Nab(fbUserSession, liw, strA0m2));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ((PreferenceGroup) this.A02).addPreference(liw);
                    }
                }
                return;
            case 6:
                List list = (List) obj;
                NNZ nnz = (NNZ) this.A00;
                if (list == null) {
                    AbstractC44810L6p.A0J(nnz.A04).A0M(EnumC46611MHt.A1i, "empty tokens", nnz.A0G);
                    OZR.A00(nnz);
                    return;
                }
                Activity activity = nnz.A00;
                Preconditions.checkNotNull(activity);
                activity.runOnUiThread(new OBL(this, list));
                NPK npkA0J = AbstractC44810L6p.A0J(nnz.A04);
                int size2 = list.size();
                String str5 = nnz.A0G;
                C62112rg c62112rgA01 = NPK.A01(npkA0J);
                if (c62112rgA01.isSampled()) {
                    String strA0Z2 = AbstractC10760Rg.A0Z(str5, EnumC46611MHt.A1j.name);
                    HashMap mapA0w5 = AnonymousClass001.A0w();
                    NHM.A02(C0RG.A0S, mapA0w5, size2);
                    NPK.A05(npkA0J, mapA0w5);
                    AbstractC44813L6s.A0z(c62112rgA01, strA0Z2, mapA0w5);
                    return;
                }
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 15:
            default:
                return;
            case 11:
                C65592y4 c65592y4 = (C65592y4) obj;
                if (c65592y4 != null && (str = c65592y4.A03) != null) {
                    AbstractC44810L6p.A1H(AbstractC44812L6r.A0x(str), (InterfaceC44543KyP) this.A02, this.A00);
                    return;
                } else {
                    thA0P = ECF.A1I("null secure FDID");
                    onFailure(thA0P);
                    return;
                }
            case 12:
                c6uo = ((NvZ) this.A00).A06;
                mZpA00 = NEc.A00((N2Z) this.A02, "success");
                mla = MLA.A0A;
                mZpA00.A01(mla);
                c6uo.A06(mZpA00);
                return;
            case 13:
                c6uo = ((NvZ) this.A00).A06;
                mZpA00 = NEc.A00((N2Z) this.A02, "success");
                mla = MLA.A05;
                mZpA00.A01(mla);
                c6uo.A06(mZpA00);
                return;
            case 14:
                Boolean bool = (Boolean) obj;
                if (bool == null || !bool.booleanValue()) {
                    ((NxS) this.A00).A0E.BQi((FbUserSession) this.A01, (MVC) this.A02);
                    return;
                } else {
                    AbstractC48678NGv.A01(((NxS) this.A00).A04);
                    return;
                }
            case 16:
                JT1 jt1 = (JT1) obj;
                if (jt1 == null) {
                    ((MYP) this.A00).A01(AnonymousClass001.A0T("Bloks payload parse result is null"));
                    return;
                }
                FbUserSession fbUserSession2 = ((NDl) this.A02).A01;
                Context context2 = (Context) this.A01;
                AbstractC36766Hcw.A02(context2, jt1, AbstractC44889LAi.A00(context2, fbUserSession2), C44871L9k.A01, C05A.A0E());
                ((MYP) this.A00).A00();
                return;
            case 17:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                ECD ecd = (ECD) this.A01;
                try {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (abstractC1519679d4 != null && (c45718Liy = (C45718Liy) abstractC1519679d4.A03) != null && (c45717Lix = (C45717Lix) c45718Liy.A0O(C45717Lix.class, -189895363)) != null && (c45716Liw = (C45716Liw) c45717Lix.A0L(439334807, C45716Liw.class, -1426863564)) != null) {
                        ImmutableList immutableListA0b = c45716Liw.A0b(-614879950, C45715Liv.class);
                        C24750yX.A0C(immutableListA0b);
                        Iterator<E> it10 = immutableListA0b.iterator();
                        while (it10.hasNext()) {
                            C45714Liu c45714Liu = (C45714Liu) ((C45715Liv) it10.next()).A0T(C45714Liu.class, 828467265);
                            if (c45714Liu != null && (obj6 = (InterfaceC61012pg) c45714Liu.A0W(C45923LmV.class, 12127835, -1078841958, -894654428)) != null && (c58462jcA0K = C18N.A0K((HT4) obj6, 994220080, 783863446)) != null && (immutableListA0c = c58462jcA0K.A0c(96356950, C119115jC.class, 627135294)) != null) {
                                Iterator<E> it11 = immutableListA0c.iterator();
                                while (it11.hasNext()) {
                                    QuickPromotionDefinition quickPromotionDefinitionA03 = QuickPromotionDefinition.Companion.A03((C119115jC) it11.next());
                                    if (quickPromotionDefinitionA03 != null) {
                                        builder.add((Object) new C119195jf(quickPromotionDefinitionA03));
                                    }
                                }
                            }
                        }
                    }
                    objA0u = Boolean.valueOf(((C2C4) ecd).A0U(new C27187CqI(C1C4.A01(builder), null)));
                } catch (Throwable th) {
                    objA0u = AbstractC22352AkD.A0u(th);
                }
                Throwable thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                    ecd.AH8(thA00);
                    return;
                }
                return;
        }
    }
}
