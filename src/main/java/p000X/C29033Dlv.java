package p000X;

import android.app.Dialog;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.presence.note.mutator.NotePromptMutator;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dlv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29033Dlv extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1453$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final long A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29033Dlv(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.f1453$t = i;
        this.A05 = obj;
        this.A01 = obj2;
        this.A04 = j;
        this.A06 = obj3;
        this.A07 = obj4;
        this.A02 = obj5;
        this.A03 = obj6;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        long j;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        int i;
        switch (this.f1453$t) {
            case 0:
                obj2 = this.A01;
                j = this.A04;
                obj3 = this.A03;
                obj4 = this.A02;
                obj5 = this.A05;
                obj6 = this.A06;
                obj7 = this.A07;
                i = 0;
                break;
            case 1:
                C27305CsL c27305CsL = (C27305CsL) this.A07;
                long j2 = this.A04;
                return new C29033Dlv((Context) this.A06, c27305CsL, interfaceC09350Kg, (Function1) this.A05, j2);
            default:
                obj5 = this.A05;
                obj2 = this.A01;
                j = this.A04;
                obj6 = this.A06;
                obj7 = this.A07;
                obj4 = this.A02;
                obj3 = this.A03;
                i = 2;
                break;
        }
        return new C29033Dlv(obj5, obj2, obj6, obj7, obj4, obj3, interfaceC09350Kg, i, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29033Dlv) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0281 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0305  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C183378k1 c183378k1;
        ECS ecs;
        C8AU c8au;
        List listA0t;
        Integer nullableInteger;
        int iIntValue;
        Object objA00 = obj;
        switch (this.f1453$t) {
            case 0:
                C0AY c0ay = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objA00);
                    C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
                    ELZ elzA02 = ((C30392ELa) AbstractC29061Hl.A04(AbstractC44953LDy.A01(c36624HaZ).A00, AbstractC44953LDy.A00(c36624HaZ), 100309)).A02(((LD7) ((AbstractC36523HXa) this.A03)).A01, this.A04);
                    this.A00 = 1;
                    objA00 = C5L7.A00(elzA02.A00(), this);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                Community community = (Community) objA00;
                C27593CyE c27593CyE = (C27593CyE) AbstractC165617oR.A0o(this.A06);
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                long jA09 = AbstractC22358AkJ.A09(community);
                long j = this.A04;
                boolean zA01 = C1289065j.A01(AbstractC22352AkD.A0l(j), jA09);
                MigColorScheme migColorScheme = (MigColorScheme) this.A05;
                Context context = ((AbstractC36523HXa) this.A03).A00;
                Function1 function1 = (Function1) this.A07;
                c27593CyE.A01(context, fbUserSession, community, new C28217DQp(function1), migColorScheme, C22592AoB.A00(function1, 41), j, zA01);
                break;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA00);
                    L7B l7b = C183378k1.A00;
                    C27305CsL c27305CsL = (C27305CsL) this.A07;
                    c183378k1 = new C183378k1(AbstractC22356AkH.A0Z(c27305CsL.A01));
                    long j2 = this.A04;
                    this.A01 = c183378k1;
                    this.A00 = 1;
                    C0PP c0ppA15 = AbstractC22357AkI.A15(this);
                    C5Qk c5QkA01 = c183378k1.A01(null, j2);
                    c5QkA01.A01.addResultCallback(C22388Ako.A00(c0ppA15, 51));
                    c27305CsL.A02 = c5QkA01;
                    objA00 = c0ppA15.A00();
                    if (objA00 == c0ay2) {
                        return c0ay2;
                    }
                } else if (i2 == 1) {
                    c183378k1 = (C183378k1) this.A01;
                    C0AX.A01(objA00);
                } else if (i2 == 2) {
                    C0AX.A01(objA00);
                    ecs = (ECS) objA00;
                    if (ecs != null && C18N.A04(ecs) != 0) {
                        C27305CsL c27305CsL2 = (C27305CsL) this.A07;
                        c8au = (C8AU) AbstractC29061Hl.A06(c27305CsL2.A00, 67360);
                        listA0t = AnonymousClass001.A0t();
                        if (ecs.mResultSet.getBoolean(0, 2)) {
                            long j3 = this.A04;
                            AbstractC202289ih.A00(C273418w.A03(c8au.A02), "not_applicable", "impression", "pn_cart_action_pill", j3);
                            this.A01 = ecs;
                            this.A02 = c8au;
                            this.A03 = listA0t;
                            this.A00 = 3;
                            C0PP c0ppA152 = AbstractC22357AkI.A15(this);
                            C22388Ako.A04(((CBO) AbstractC29061Hl.A06(c27305CsL2.A00, 99773)).A00(null, j3), c0ppA152, 53);
                            objA00 = c0ppA152.A00();
                            if (objA00 == c0ay2) {
                                return c0ay2;
                            }
                            ECS ecs2 = (ECS) objA00;
                            if (ecs2 != null) {
                                listA0t.add(C27305CsL.A00((Context) this.A06, C9YZ.A0B, AbstractC22352AkD.A0k((ecs2 != null || C18N.A04(ecs2) <= 0) ? 0 : (int) AbstractC22353AkE.A07(ecs2, 0, 1))));
                            }
                        }
                        C27305CsL c27305CsL3 = (C27305CsL) this.A07;
                        if (C18N.A1X(C1CO.A08(), 36322482587782040L)) {
                            iIntValue = nullableInteger.intValue();
                            if (iIntValue != 1) {
                            }
                        }
                        Context context2 = (Context) this.A06;
                        String strValueOf = String.valueOf(this.A04);
                        this.A01 = ecs;
                        this.A02 = c8au;
                        this.A03 = listA0t;
                        this.A00 = 4;
                        C0PP c0ppA153 = AbstractC22357AkI.A15(this);
                        ((C30449ENp) C273318u.A05(context2, 98825)).A00(c27305CsL3.A00, strValueOf, AbstractC22352AkD.A0v(c0ppA153, 35));
                        objA00 = c0ppA153.A00();
                        if (objA00 == c0ay2) {
                        }
                        if (AnonymousClass001.A1U(objA00)) {
                        }
                        Function1 function12 = (Function1) this.A05;
                        function12.invoke(listA0t);
                        if (ecs.mResultSet.getBoolean(0, 2)) {
                        }
                    }
                    ((Function1) this.A05).invoke(C17700kr.A00);
                    break;
                } else if (i2 == 3) {
                    listA0t = (List) this.A03;
                    c8au = (C8AU) this.A02;
                    ecs = (ECS) this.A01;
                    C0AX.A01(objA00);
                    ECS ecs22 = (ECS) objA00;
                    listA0t.add(C27305CsL.A00((Context) this.A06, C9YZ.A0B, AbstractC22352AkD.A0k((ecs22 != null || C18N.A04(ecs22) <= 0) ? 0 : (int) AbstractC22353AkE.A07(ecs22, 0, 1))));
                    C27305CsL c27305CsL32 = (C27305CsL) this.A07;
                    if (C18N.A1X(C1CO.A08(), 36322482587782040L) && (nullableInteger = ecs.mResultSet.getNullableInteger(0, 8)) != null) {
                        iIntValue = nullableInteger.intValue();
                        if (iIntValue != 1) {
                            long j4 = this.A04;
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "p2b_diff_msgr_consumer_actions_impression");
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A0J("user_id");
                                AbstractC93744aC.A1A(c62112rgA0A, j4);
                                c62112rgA0A.A5q(C8VO.IN_PERSISTENT_NAV, "entrypoint");
                                c62112rgA0A.A5q(C9ZY.LEAD_FORM_BOOK_NOW, "action_type");
                                c62112rgA0A.Beo();
                            }
                            listA0t.add(C27305CsL.A00((Context) this.A06, C9YZ.A0A, null));
                        } else if (iIntValue == 2) {
                            long j5 = this.A04;
                            C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "p2b_diff_msgr_consumer_actions_impression");
                            if (c62112rgA0A2.isSampled()) {
                                c62112rgA0A2.A0J("user_id");
                                AbstractC93744aC.A1A(c62112rgA0A2, j5);
                                c62112rgA0A2.A5q(C8VO.IN_PERSISTENT_NAV, "entrypoint");
                                c62112rgA0A2.A5q(C9ZY.LEAD_FORM_GET_QUOTE, "action_type");
                                c62112rgA0A2.Beo();
                            }
                            listA0t.add(C27305CsL.A00((Context) this.A06, C9YZ.A0D, null));
                        }
                    }
                    Context context22 = (Context) this.A06;
                    String strValueOf2 = String.valueOf(this.A04);
                    this.A01 = ecs;
                    this.A02 = c8au;
                    this.A03 = listA0t;
                    this.A00 = 4;
                    C0PP c0ppA1532 = AbstractC22357AkI.A15(this);
                    ((C30449ENp) C273318u.A05(context22, 98825)).A00(c27305CsL32.A00, strValueOf2, AbstractC22352AkD.A0v(c0ppA1532, 35));
                    objA00 = c0ppA1532.A00();
                    if (objA00 == c0ay2) {
                        return c0ay2;
                    }
                    if (AnonymousClass001.A1U(objA00)) {
                    }
                    Function1 function122 = (Function1) this.A05;
                    function122.invoke(listA0t);
                    if (ecs.mResultSet.getBoolean(0, 2)) {
                    }
                } else if (i2 != 4) {
                    C0AX.A01(objA00);
                    break;
                } else {
                    listA0t = (List) this.A03;
                    c8au = (C8AU) this.A02;
                    ecs = (ECS) this.A01;
                    C0AX.A01(objA00);
                    if (AnonymousClass001.A1U(objA00)) {
                        AbstractC202289ih.A00(C273418w.A03(c8au.A02), "not_applicable", "impression", "pn_catalog_action_pill", this.A04);
                        listA0t.add(C27305CsL.A00((Context) this.A06, C9YZ.A0C, null));
                    }
                    Function1 function1222 = (Function1) this.A05;
                    function1222.invoke(listA0t);
                    if (ecs.mResultSet.getBoolean(0, 2)) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj2 : listA0t) {
                            if (((C194929Hh) obj2).A04 != C9YZ.A0B) {
                                arrayListA0t.add(obj2);
                            }
                        }
                        C27305CsL c27305CsL4 = (C27305CsL) this.A07;
                        InterfaceC17500kW interfaceC17500kWA00 = C5U6.A00(AbstractC22356AkH.A0Z(c27305CsL4.A01), "get_messenger_shopping_cart_status");
                        C28960Djd c28960Djd = new C28960Djd((Context) this.A06, c27305CsL4, arrayListA0t, function1222, this.A04);
                        this.A01 = null;
                        this.A02 = null;
                        this.A03 = null;
                        this.A00 = 5;
                        if (interfaceC17500kWA00.collect(c28960Djd, this) == c0ay2) {
                            return c0ay2;
                        }
                    }
                }
                if (AnonymousClass001.A01(objA00) == 0) {
                    long j6 = this.A04;
                    this.A01 = null;
                    this.A00 = 2;
                    C0PP c0ppA154 = AbstractC22357AkI.A15(this);
                    C22388Ako.A04(c183378k1.A00(null, j6), c0ppA154, 52);
                    objA00 = c0ppA154.A00();
                    if (objA00 == c0ay2) {
                        return c0ay2;
                    }
                    ecs = (ECS) objA00;
                    if (ecs != null) {
                        C27305CsL c27305CsL22 = (C27305CsL) this.A07;
                        c8au = (C8AU) AbstractC29061Hl.A06(c27305CsL22.A00, 67360);
                        listA0t = AnonymousClass001.A0t();
                        if (ecs.mResultSet.getBoolean(0, 2)) {
                        }
                        C27305CsL c27305CsL322 = (C27305CsL) this.A07;
                        if (C18N.A1X(C1CO.A08(), 36322482587782040L)) {
                        }
                        Context context222 = (Context) this.A06;
                        String strValueOf22 = String.valueOf(this.A04);
                        this.A01 = ecs;
                        this.A02 = c8au;
                        this.A03 = listA0t;
                        this.A00 = 4;
                        C0PP c0ppA15322 = AbstractC22357AkI.A15(this);
                        ((C30449ENp) C273318u.A05(context222, 98825)).A00(c27305CsL322.A00, strValueOf22, AbstractC22352AkD.A0v(c0ppA15322, 35));
                        objA00 = c0ppA15322.A00();
                        if (objA00 == c0ay2) {
                        }
                        if (AnonymousClass001.A1U(objA00)) {
                        }
                        Function1 function12222 = (Function1) this.A05;
                        function12222.invoke(listA0t);
                        if (ecs.mResultSet.getBoolean(0, 2)) {
                        }
                    }
                }
                ((Function1) this.A05).invoke(C17700kr.A00);
                break;
            default:
                C0AY c0ay3 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA00);
                    ((Dialog) AbstractC165607oQ.A14(this.A07)).show();
                    C273418w.A0G((C273418w) this.A02);
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    String strValueOf3 = String.valueOf(this.A04);
                    this.A00 = 1;
                    if (NotePromptMutator.A00(fbUserSession2, strValueOf3, this) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                NotePromptsLoader notePromptsLoader = (NotePromptsLoader) AbstractC165607oQ.A14(this.A03);
                Context context3 = (Context) this.A05;
                C24750yX.A0G(context3, 0);
                NotePromptsLoader.A01(notePromptsLoader.A01, notePromptsLoader);
                AbstractC22358AkJ.A1X((C0K4) this.A07);
                AbstractC22352AkD.A1R(this.A06);
                AbstractC272018e.A05(83299);
                D16.A00(context3, C18N.A0t(context3, 2132029220));
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29033Dlv(Context context, C27305CsL c27305CsL, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, long j) {
        super(2, interfaceC09350Kg);
        this.f1453$t = 1;
        this.A07 = c27305CsL;
        this.A04 = j;
        this.A05 = function1;
        this.A06 = context;
    }
}
