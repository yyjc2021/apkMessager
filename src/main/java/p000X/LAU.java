package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class LAU {
    public static final LAU $redex_init_class = null;
    public final LAV A00 = new LAV(this);
    public volatile ReqContext A01;

    static {
        AbstractC056702i.A00();
    }

    public void A01(Object... objArr) {
        ReqContext reqContextA04 = C03H.A04("FbAsyncTask", ReqContextTypeResolver.resolveName("fb_async_task"));
        reqContextA04.close();
        this.A01 = reqContextA04;
        this.A00.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, objArr);
    }

    public Object A02(Object... objArr) throws Exception {
        ArrayList arrayListA0t;
        String str;
        String str2;
        Uri uriFromFile;
        File fileA08;
        if (this instanceof LWS) {
            LWS lws = (LWS) this;
            return Boolean.valueOf(((C5YK) C273418w.A0D(lws.A02)).A00(ECJ.A0A(lws.A01)));
        }
        if (!(this instanceof LWU)) {
            LWT lwt = (LWT) this;
            if (lwt.f2735$t == 0) {
                C99414kg c99414kg = (C99414kg) lwt.A01;
                C99454kk c99454kk = c99414kg.A04;
                try {
                    JSONArray jSONArray = new JSONArray(AbstractC99654l4.A00(c99454kk.A00, c99454kk.A0D, "[]"));
                    C066307b c066307bA09 = AbstractC066207a.A09(0, jSONArray.length());
                    arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = c066307bA09.iterator();
                    while (it.hasNext()) {
                        AbstractC44813L6s.A1B(arrayListA0t, jSONArray, AbstractC22352AkD.A03(it));
                    }
                } catch (Exception unused) {
                    arrayListA0t = AnonymousClass001.A0t();
                }
                boolean zA1X = C18N.A1X(c99414kg.A05.A00, 36311728004337415L);
                OTH oth = (OTH) lwt.A00;
                if (zA1X) {
                    oth.CQR(arrayListA0t);
                    return null;
                }
                N7R.A00(new OAZ(oth, arrayListA0t));
                return null;
            }
            C24750yX.A0G(C272118f.A01(16518), 1);
            C99414kg c99414kg2 = (C99414kg) lwt.A01;
            FbUserSession fbUserSession = c99414kg2.A03;
            Context context = c99414kg2.A02;
            C1CO.A08();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C47663Mm9 c47663Mm9 = new C47663Mm9((C47662Mm8) lwt.A00);
            try {
                Object objInvoke = N51.class.getMethod("create", null).invoke(null, null);
                C24750yX.A0K(objInvoke, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillPersonalizationQuery.Builder");
                AbstractC99564kv.A00(context, fbUserSession, C0RG.A0C).ASb(C49369Nmt.A00, new C44962LEl(c47663Mm9, 2), ((NnE) objInvoke).ACR());
                return null;
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        }
        LWU lwu = (LWU) this;
        switch (lwu.f2736$t) {
            case 0:
                Iterator itA12 = AnonymousClass001.A12((Map) lwu.A01);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    String str3 = (String) entryA13.getKey();
                    Map map = (Map) entryA13.getValue();
                    ((NKz) lwu.A03).A02((Context) lwu.A00, (C49044Nfa) lwu.A02, AbstractC93744aC.A0t("url", map), AbstractC93744aC.A0t("file_name", map), str3, AbstractC93744aC.A0t(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, map));
                }
                return null;
            case 1:
                C99414kg c99414kg3 = (C99414kg) lwu.A03;
                ContactEntryModel contactEntryModel = (ContactEntryModel) lwu.A01;
                OW0 ow0 = (OW0) lwu.A00;
                EnumC46598MHg enumC46598MHg = (EnumC46598MHg) lwu.A02;
                C24750yX.A0G(enumC46598MHg, 2);
                try {
                    C99444kj c99444kj = c99414kg3.A01;
                    C49113Ngj c49113Ngj = new C49113Ngj(ow0, c99414kg3);
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(174);
                    AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                    ContactValuesModel contactValuesModel = contactEntryModel.A00;
                    C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, contactValuesModel.A00, "family_name");
                    C06T.A00(c06tA0Q, contactValuesModel.A01, "given_name");
                    C06T.A00(c06tA0Q, contactValuesModel.A03, "address_level1");
                    C06T.A00(c06tA0Q, contactValuesModel.A04, "address_level2");
                    C06T.A00(c06tA0Q, contactValuesModel.A05, "address_level3");
                    C06T.A00(c06tA0Q, contactValuesModel.A06, "address_level4");
                    C06T.A00(c06tA0Q, contactValuesModel.A07, "address_line1");
                    C06T.A00(c06tA0Q, contactValuesModel.A08, "address_line2");
                    C06T.A00(c06tA0Q, contactValuesModel.A09, "address_line3");
                    C06T.A00(c06tA0Q, contactValuesModel.A0E, "street_address");
                    C06T.A00(c06tA0Q, contactValuesModel.A0A, "country");
                    C06T.A00(c06tA0Q, contactValuesModel.A0B, AbstractC50862Ofx.A00(215));
                    C06T.A00(c06tA0Q, contactValuesModel.A0D, "postal_code");
                    C06T.A00(c06tA0Q, contactValuesModel.A0C, "email");
                    C06T.A00(c06tA0Q, contactValuesModel.A0F, "tel");
                    C06T.A00(c06tA0Q, contactValuesModel.A0G, "tel_area_code");
                    C06T.A00(c06tA0Q, contactValuesModel.A0H, "tel_country_code");
                    C06T.A00(c06tA0Q, contactValuesModel.A0I, "tel_local");
                    C06T.A00(c06tA0Q, contactValuesModel.A0J, "tel_local_prefix");
                    C06T.A00(c06tA0Q, contactValuesModel.A0K, "tel_local_suffix");
                    C06T.A00(c06tA0Q, contactValuesModel.A0L, "tel_national");
                    AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, "data");
                    if (AbstractC44811L6q.A1W(c99444kj.A01, AbstractC99644l3.A0R)) {
                        c58472jeA0H.A0A("email_ent_id", contactEntryModel.A03);
                        c58472jeA0H.A0A("phone_ent_id", contactEntryModel.A07);
                        str = contactEntryModel.A06;
                        str2 = "mailing_address_ent_id";
                    } else {
                        str = contactEntryModel.A04;
                        str2 = "ent_id";
                    }
                    c58472jeA0H.A0A(str2, str);
                    try {
                        Object objA0s = AbstractC36438HSt.A0s(N52.class);
                        C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillSaveContactDataMutation.BuilderForRequest");
                        C49403NnW c49403NnW = (C49403NnW) objA0s;
                        c49403NnW.A01.A01(c58472jeA0H, "request");
                        InterfaceC76663fk interfaceC76663fkACR = c49403NnW.ACR();
                        C99434ki c99434ki = c99444kj.A02;
                        String str4 = c99444kj.A04;
                        EnumC99524kr enumC99524kr = EnumC99524kr.A03;
                        String str5 = contactEntryModel.A04;
                        List listA0m = AbstractC12100Xa.A0m(AbstractC100254m8.A06(contactValuesModel).keySet());
                        Integer num = C0RG.A0C;
                        NMS.A01(enumC99524kr, enumC46598MHg, c99434ki, null, num, str4, str5, listA0m);
                        AbstractC99564kv.A00(c99444kj.A00, c99444kj.A03, num).ASb(new LEQ(2, c99444kj, contactEntryModel, enumC46598MHg), new C49379Nn3(0, contactEntryModel, enumC46598MHg, c99444kj, c49113Ngj), interfaceC76663fkACR);
                        return null;
                    } catch (Exception e2) {
                        if ((e2 instanceof ClassNotFoundException) || (e2 instanceof IllegalAccessException) || (e2 instanceof InstantiationException) || (e2 instanceof InvocationTargetException) || (e2 instanceof NoSuchMethodException)) {
                            throw AnonymousClass001.A0U(e2);
                        }
                        throw e2;
                    }
                } catch (Exception e3) {
                    C18960nH.A0H(AbstractC93724aA.A00(591), "Error creating multiple save autofill request", e3);
                    ow0.C3X();
                    return null;
                }
            default:
                C2D2[] c2d2Arr = (C2D2[]) objArr;
                C24750yX.A0G(c2d2Arr, 0);
                try {
                    try {
                        Object objA09 = c2d2Arr[0].A09();
                        C24750yX.A0K(objA09, ECE.A00(16));
                        Bitmap bitmap = ((C2D5) objA09).A04;
                        C24750yX.A0C(bitmap);
                        if (bitmap.isRecycled()) {
                            uriFromFile = Uri.EMPTY;
                        } else {
                            uriFromFile = null;
                            if (!bitmap.isRecycled() && (fileA08 = AbstractC44814L6t.A0F().A08(C0RG.A00, ".fbavatar_", ".png")) != null) {
                                FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA08);
                                try {
                                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamA0b);
                                    fileOutputStreamA0b.close();
                                    uriFromFile = Uri.fromFile(fileA08);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        C0GM.A00(fileOutputStreamA0b, th);
                                        throw th2;
                                    }
                                }
                            }
                            if (uriFromFile == null) {
                                uriFromFile = Uri.EMPTY;
                            }
                        }
                    } catch (IOException unused2) {
                        uriFromFile = Uri.EMPTY;
                    }
                    return uriFromFile;
                } finally {
                    C2D2.A04(c2d2Arr[0]);
                }
        }
    }

    public void A03() {
        if (this instanceof LWS) {
            ECH.A0e(((LWS) this).A03).A02(new C152387Av("Updating quick translations ..."));
        }
    }

    public void A04(Object obj) {
        Uri uriA06;
        if (this instanceof LWS) {
            ECH.A0e(((LWS) this).A03).A02(new C152387Av(AnonymousClass001.A1U(obj) ? "Updated quick translations" : "Could not update quick translations"));
            return;
        }
        if (this instanceof LWU) {
            LWU lwu = (LWU) this;
            if (2 - lwu.f2736$t != 0 || (uriA06 = (Uri) obj) == null || uriA06.equals(Uri.EMPTY)) {
                return;
            }
            Context context = ((JPZ) lwu.A01).A00;
            try {
                Intent type = AnonymousClass001.A08("android.intent.action.SEND").setType("image/png");
                C24750yX.A0C(type);
                if (AnonymousClass001.A1Q(uriA06, "file")) {
                    uriA06 = C12190Xj.A01(context).A06(AnonymousClass001.A0G(uriA06.getPath()));
                }
                AbstractC12120Xc.A01(type, new Uri[]{uriA06}, false);
                AbstractC44811L6q.A0M().A0B(context, Intent.createChooser(type, context.getString(2132022585)));
            } catch (IOException unused) {
            }
        }
    }
}
