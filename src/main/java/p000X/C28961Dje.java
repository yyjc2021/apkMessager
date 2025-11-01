package p000X;

import android.content.ContentProviderOperation;
import android.content.Context;
import android.content.OperationApplicationException;
import android.net.Uri;
import android.provider.ContactsContract;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.pinnedmessages.bottomsheet.MsysPinnedMessagesListBottomSheet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dje, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28961Dje implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f1410$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C28961Dje(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1410$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A00 = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x033e  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        C0CN c0cn;
        int i;
        Object obj3;
        boolean zA1T;
        boolean zA1T2;
        boolean zA1T3;
        C56413S5h c56413S5h;
        InterfaceC89424Fb interfaceC89424Fb;
        E6D e6d;
        C23924BRb c23924BRbA01;
        BTP btp;
        BOA boa;
        C23432B8b c23432B8bA0w;
        HT4 ht4A0O;
        HT4 ht4A0J;
        BOA boa2;
        C23432B8b c23432B8bA0w2;
        HT4 ht4A0O2;
        HT4 ht4A0J2;
        switch (this.f1410$t) {
            case 0:
                if (obj instanceof TZ0) {
                    obj3 = this.A02;
                } else {
                    if ((obj instanceof TZ2) || (obj instanceof TZ1)) {
                        obj2 = this.A02;
                    } else if (obj instanceof C58600TYy) {
                        obj3 = this.A01;
                    } else if (obj instanceof C58597TYv) {
                        obj2 = this.A01;
                    } else if (!(obj instanceof C58599TYx)) {
                        if (obj instanceof C58596TYu) {
                            obj2 = this.A00;
                        }
                        boolean z = false;
                        zA1T = C18O.A1T(((C0CN) this.A02).element);
                        zA1T2 = C18O.A1T(((C0CN) this.A01).element);
                        zA1T3 = C18O.A1T(((C0CN) this.A00).element);
                        c56413S5h = (C56413S5h) this.A03;
                        if (c56413S5h.A03 != zA1T) {
                            c56413S5h.A03 = zA1T;
                            z = true;
                        }
                        if (c56413S5h.A02 != zA1T2) {
                            c56413S5h.A02 = zA1T2;
                            z = true;
                        }
                        if (c56413S5h.A01 != zA1T3) {
                            c56413S5h.A01 = zA1T3;
                        } else if (z) {
                        }
                        AbstractC57407Sml.A00(c56413S5h);
                        break;
                    } else {
                        obj3 = this.A00;
                    }
                    c0cn = (C0CN) obj2;
                    i = c0cn.element - 1;
                    c0cn.element = i;
                    boolean z2 = false;
                    zA1T = C18O.A1T(((C0CN) this.A02).element);
                    zA1T2 = C18O.A1T(((C0CN) this.A01).element);
                    zA1T3 = C18O.A1T(((C0CN) this.A00).element);
                    c56413S5h = (C56413S5h) this.A03;
                    if (c56413S5h.A03 != zA1T) {
                    }
                    if (c56413S5h.A02 != zA1T2) {
                    }
                    if (c56413S5h.A01 != zA1T3) {
                    }
                    AbstractC57407Sml.A00(c56413S5h);
                }
                c0cn = (C0CN) obj3;
                i = c0cn.element + 1;
                c0cn.element = i;
                boolean z22 = false;
                zA1T = C18O.A1T(((C0CN) this.A02).element);
                zA1T2 = C18O.A1T(((C0CN) this.A01).element);
                zA1T3 = C18O.A1T(((C0CN) this.A00).element);
                c56413S5h = (C56413S5h) this.A03;
                if (c56413S5h.A03 != zA1T) {
                }
                if (c56413S5h.A02 != zA1T2) {
                }
                if (c56413S5h.A01 != zA1T3) {
                }
                AbstractC57407Sml.A00(c56413S5h);
                break;
            case 1:
                C0AW c0aw = (C0AW) obj;
                Object obj4 = c0aw.value;
                Throwable thA00 = C0AW.A00(obj4);
                C23862BOp c23862BOp = null;
                if (thA00 == null) {
                    if (obj4 instanceof C0AK) {
                        obj4 = null;
                    }
                    InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj4;
                    C23862BOp c23862BOp2 = (interfaceC50532OXf == null || (boa2 = (BOA) interfaceC50532OXf.BAr()) == null || (c23432B8bA0w2 = boa2.A0w()) == null || (ht4A0O2 = AbstractC22353AkE.A0O(c23432B8bA0w2, B8Y.class, -941390668, 956372493, -1158743567)) == null || (ht4A0J2 = C18N.A0J(ht4A0O2, B8X.class, -678441044, -1290731580)) == null) ? null : (C23862BOp) AbstractC165607oQ.A0H(ht4A0J2, C23862BOp.class, 1242864218, -459289746);
                    Object obj5 = c0aw.value;
                    if (obj5 instanceof C0AK) {
                        obj5 = null;
                    }
                    InterfaceC50532OXf interfaceC50532OXf2 = (InterfaceC50532OXf) obj5;
                    if (interfaceC50532OXf2 != null && (boa = (BOA) interfaceC50532OXf2.BAr()) != null && (c23432B8bA0w = boa.A0w()) != null && (ht4A0O = AbstractC22353AkE.A0O(c23432B8bA0w, C23431B8a.class, 254519497, -1526743966, 1047181184)) != null && (ht4A0J = C18N.A0J(ht4A0O, B8Z.class, -678441044, -1586419636)) != null) {
                        c23862BOp = (C23862BOp) AbstractC165607oQ.A0H(ht4A0J, C23862BOp.class, 1242864218, -459289746);
                    }
                    if ((c23862BOp2 != null && (c23924BRbA01 = DA8.A01((Context) this.A01, (FbUserSession) this.A02, c23862BOp2)) != null) || (c23862BOp != null && (c23924BRbA01 = DA8.A01((Context) this.A01, (FbUserSession) this.A02, c23862BOp)) != null)) {
                        AbstractC22357AkI.A0O(((AiBotImmersivePreviewFetchService) this.A03).A03).A0D("graphql_query_success");
                        interfaceC89424Fb = (InterfaceC89424Fb) this.A00;
                        btp = new BTP(DKI.A00, C24750yX.A07(c23924BRbA01), 4);
                        interfaceC89424Fb.DGA(btp);
                        break;
                    } else {
                        C81093pf c81093pfA0O = AbstractC22357AkI.A0O(((AiBotImmersivePreviewFetchService) this.A03).A03);
                        c81093pfA0O.A0G("graphql_query_failure", "aiBotPreviewItem is null");
                        c81093pfA0O.A0A(C0RG.A01);
                        interfaceC89424Fb = (InterfaceC89424Fb) this.A00;
                        e6d = DKD.A00;
                    }
                } else {
                    AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = (AiBotImmersivePreviewFetchService) this.A03;
                    interfaceC89424Fb = (InterfaceC89424Fb) this.A00;
                    C81093pf c81093pfA0O2 = AbstractC22357AkI.A0O(aiBotImmersivePreviewFetchService.A03);
                    c81093pfA0O2.A0G("graphql_query_failure", thA00.getMessage());
                    c81093pfA0O2.A0A(C0RG.A01);
                    String message = thA00.getMessage();
                    e6d = (message == null || !AbstractC22354AkF.A1a(message, "1675030")) ? DKD.A00 : DKC.A00;
                }
                btp = new BTP(e6d, (List) null, 6);
                interfaceC89424Fb.DGA(btp);
                break;
            case 2:
                Map map = (Map) obj;
                C27157Cpo c27157Cpo = (C27157Cpo) this.A03;
                Object obj6 = this.A01;
                List<C23926BRd> list = (List) this.A02;
                Context context = (Context) this.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (C23926BRd c23926BRd : list) {
                    String str = c23926BRd.A03;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    int length = str.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        AbstractC22364AkP.A19(str, sbA0k, i2);
                    }
                    Number numberA0m = C18N.A0m(sbA0k.toString(), map);
                    if (numberA0m != null) {
                        int i3 = c23926BRd.A00;
                        int i4 = c23926BRd.A01;
                        long jLongValue = numberA0m.longValue();
                        String str2 = c23926BRd.A02;
                        C24750yX.A0G(str2, 5);
                        BQ9 bq9 = new BQ9();
                        bq9.A00 = i3;
                        bq9.A01 = i4;
                        bq9.A04 = str;
                        bq9.A02 = jLongValue;
                        bq9.A03 = str2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(bq9);
                    }
                }
                C273418w.A0G(c27157Cpo.A01);
                C272118f.A01(68747);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    BQ9 bq92 = (BQ9) it.next();
                    ArrayList<ContentProviderOperation> arrayListA0t2 = AnonymousClass001.A0t();
                    if (C18N.A1X(C1CO.A0A(obj6), 36323517674836251L)) {
                        String str3 = bq92.A04;
                        String str4 = bq92.A03;
                        ContentProviderOperation.Builder builderWithValue = ContentProviderOperation.newInsert(C27706D0q.A00(ContactsContract.RawContacts.CONTENT_URI)).withValue(C18M.A00(41), AnonymousClass000.A00(14)).withValue(C18M.A00(153), "Messenger");
                        C24750yX.A0C(builderWithValue);
                        arrayListA0t2.add(builderWithValue.build());
                        int size = arrayListA0t2.size() - 1;
                        Uri uri = ContactsContract.Data.CONTENT_URI;
                        ContentProviderOperation.Builder builderWithValue2 = ContentProviderOperation.newInsert(C27706D0q.A00(uri)).withValue("mimetype", AbstractC44809L6o.A00(576)).withValueBackReference("raw_contact_id", size).withValue("data1", str4);
                        arrayListA0t2.add(builderWithValue2.build());
                        ContentProviderOperation contentProviderOperationBuild = ContentProviderOperation.newInsert(C27706D0q.A00(uri)).withValue("mimetype", "vnd.android.cursor.item/com.facebook.messenger.chat").withValueBackReference("raw_contact_id", size).withValue("data1", str3).withValue("data2", context.getString(2132026271)).withValue("data3", context.getString(2132026270)).build();
                        C24750yX.A0C(contentProviderOperationBuild);
                        arrayListA0t2.add(contentProviderOperationBuild);
                        arrayListA0t2.add(builderWithValue2.build());
                        context.checkSelfPermission(AnonymousClass000.A00(25));
                        if (!arrayListA0t2.isEmpty()) {
                            try {
                                C24750yX.A0F(context.getContentResolver().applyBatch(C18M.A00(79), arrayListA0t2));
                            } catch (OperationApplicationException e) {
                                C18960nH.A0H("PhonebookRepository", "Error while adding messenger row to contact book", e);
                            }
                        }
                    }
                }
                break;
            case 3:
                MsysPinnedMessagesListBottomSheet.A06((FbUserSession) this.A00, (BTS) obj, (ThreadKey) this.A02, (MsysPinnedMessagesListBottomSheet) this.A03, (C168337u4) this.A01);
                break;
            default:
                InterfaceC44189KsX interfaceC44189KsX = (InterfaceC44189KsX) obj;
                InterfaceC44804L6j interfaceC44804L6j = (InterfaceC44804L6j) this.A03;
                C41715JmL c41715JmLAod = interfaceC44804L6j.Aod();
                KKK kkk = (KKK) this.A00;
                C41715JmL.A00(kkk != null ? kkk.A00() : null, c41715JmLAod, interfaceC44189KsX, null, new C22687Apn(46, this.A01, interfaceC44804L6j, kkk, this.A02), new C43744KkS(interfaceC44804L6j, 49), new C43762Kkk(interfaceC44804L6j, 0), C43656Kj0.A00);
                break;
        }
        return C0Es.A00;
    }
}
