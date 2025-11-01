package p000X;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

@DebugMetadata(m488c = "libraries.access.src.main.bloks.impl.FxAccessLibraryUnifiedBloksImpl$fetchAuthDataWithUnifiedAPI$2", m489f = "FxAccessLibraryUnifiedBloksImpl.kt", i = {}, m490l = {117}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.OLt */
/* loaded from: classes9.dex */
public final class C50313OLt extends C0NU implements Function2 {
    public final /* synthetic */ C03G $accountItems;
    public final /* synthetic */ Set $accountType;
    public final /* synthetic */ List $authData;
    public final /* synthetic */ C118825ig $bloksContext;
    public final /* synthetic */ String $callerName;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C4D0 $coroutineScope;
    public final /* synthetic */ String $credentialSource;
    public final /* synthetic */ EnumC1081956b $initiator;
    public final /* synthetic */ AnonymousClass473 $session;
    public final /* synthetic */ String $waterfallId;
    public Object L$0;
    public int label;
    public final /* synthetic */ C41647Jl4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50313OLt(Context context, C118825ig c118825ig, AnonymousClass473 anonymousClass473, String str, String str2, String str3, List list, Set set, InterfaceC09350Kg interfaceC09350Kg, C03G c03g, C4D0 c4d0, EnumC1081956b enumC1081956b, C41647Jl4 c41647Jl4) {
        super(2, interfaceC09350Kg);
        this.this$0 = c41647Jl4;
        this.$initiator = enumC1081956b;
        this.$accountType = set;
        this.$credentialSource = str;
        this.$context = context;
        this.$coroutineScope = c4d0;
        this.$callerName = str2;
        this.$session = anonymousClass473;
        this.$bloksContext = c118825ig;
        this.$waterfallId = str3;
        this.$accountItems = c03g;
        this.$authData = list;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C41647Jl4 c41647Jl4 = this.this$0;
        EnumC1081956b enumC1081956b = this.$initiator;
        Set set = this.$accountType;
        String str = this.$credentialSource;
        Context context = this.$context;
        C4D0 c4d0 = this.$coroutineScope;
        String str2 = this.$callerName;
        AnonymousClass473 anonymousClass473 = this.$session;
        return new C50313OLt(context, this.$bloksContext, anonymousClass473, str, str2, this.$waterfallId, this.$authData, set, interfaceC09350Kg, this.$accountItems, c4d0, enumC1081956b, c41647Jl4);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C50313OLt) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:150:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x01c6  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C03G c03g;
        EnumC1082056c[] enumC1082056cArr;
        Set setA07;
        EnumC1082056c enumC1082056c;
        String str;
        String str2;
        String str3;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            EnumC1081956b enumC1081956b = this.$initiator;
            Set<EnumC1081956b> set = this.$accountType;
            String str4 = this.$credentialSource;
            LinkedHashSet<C1082256e> linkedHashSetA1B = AbstractC165607oQ.A1B();
            for (EnumC1081956b enumC1081956b2 : set) {
                int iOrdinal = enumC1081956b2.ordinal();
                String strA00 = AbstractC22351AkC.A00(67);
                switch (iOrdinal) {
                    case 0:
                    case 1:
                        if (enumC1081956b != EnumC1081956b.A0E && enumC1081956b != EnumC1081956b.A0F && enumC1081956b != EnumC1081956b.A0G) {
                            if (enumC1081956b == EnumC1081956b.A0B) {
                                strA00 = "account_manager";
                                break;
                            }
                        } else {
                            strA00 = "content_provider";
                            break;
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 6:
                    case 7:
                    case 9:
                    case 11:
                    default:
                        strA00 = null;
                        break;
                    case 5:
                    case 10:
                    case 12:
                        break;
                    case 8:
                        break;
                }
                C24750yX.A0G(enumC1081956b, 0);
                if (str4 != null) {
                    int iHashCode = str4.hashCode();
                    if (iHashCode != -1449787689) {
                        if (iHashCode == -1086436876) {
                            if (!str4.equals("active_account")) {
                            }
                            enumC1082056c = EnumC1082056c.A02;
                        } else if (iHashCode == 320267934 && str4.equals("saved_accounts")) {
                            enumC1082056c = EnumC1082056c.A05;
                        }
                        if (enumC1081956b2 == EnumC1081956b.A03) {
                            if (enumC1081956b != EnumC1081956b.A0E) {
                                enumC1082056cArr = new EnumC1082056c[]{EnumC1082056c.A02, EnumC1082056c.A05};
                                setA07 = AbstractC23750vr.A07(enumC1082056cArr);
                            }
                            enumC1082056c = EnumC1082056c.A02;
                        }
                    } else {
                        if (str4.equals("inactive_logged_in_accounts")) {
                            enumC1082056c = EnumC1082056c.A04;
                        }
                        if (enumC1081956b2 == EnumC1081956b.A03) {
                        }
                    }
                    setA07 = C18N.A13(enumC1082056c);
                } else if (enumC1081956b2 == EnumC1081956b.A03 || enumC1081956b2 == EnumC1081956b.A04 || enumC1081956b2 == EnumC1081956b.A0B) {
                    if (enumC1081956b != EnumC1081956b.A0E && enumC1081956b != EnumC1081956b.A0F && enumC1081956b != EnumC1081956b.A0G) {
                        enumC1082056cArr = new EnumC1082056c[]{EnumC1082056c.A02, EnumC1082056c.A05};
                        setA07 = AbstractC23750vr.A07(enumC1082056cArr);
                    }
                    enumC1082056c = EnumC1082056c.A02;
                    setA07 = C18N.A13(enumC1082056c);
                } else {
                    if (enumC1081956b2 == EnumC1081956b.A09 || enumC1081956b2 == EnumC1081956b.A02) {
                        enumC1082056cArr = new EnumC1082056c[]{EnumC1082056c.A02, EnumC1082056c.A05, EnumC1082056c.A04};
                        setA07 = AbstractC23750vr.A07(enumC1082056cArr);
                    }
                    enumC1082056c = EnumC1082056c.A02;
                    setA07 = C18N.A13(enumC1082056c);
                }
                if (strA00 == null) {
                    String strA0Z = AnonymousClass001.A0Z(enumC1081956b2, "Invalid Resolver Type For AppSource: ", AnonymousClass001.A0k());
                    C24750yX.A0G(strA0Z, 1);
                    Log.e("FxAccessLibraryUnifiedBloksImpl", strA0Z);
                } else {
                    Iterator it = setA07.iterator();
                    while (it.hasNext()) {
                        linkedHashSetA1B.add(new C1082256e(null, C18O.A0x("resolver_type", strA00), enumC1081956b2, (EnumC1082056c) it.next()));
                    }
                }
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (C1082256e c1082256e : linkedHashSetA1B) {
                this.$context.getPackageName();
                C4D0 c4d0 = this.$coroutineScope;
                Context context = this.$context;
                String str5 = this.$callerName;
                AnonymousClass473 anonymousClass473 = this.$session;
                C118825ig c118825ig = this.$bloksContext;
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                arrayListA0t.add(AbstractC33121bL.A0D(context, c118825ig, anonymousClass473, str5, "FxAccessLibraryUnifiedBloksImpl", this.$waterfallId, C8RU.A01, c4d0, c1082256e));
            }
            c03g = this.$accountItems;
            C4BV[] c4bvArr = (C4BV[]) arrayListA0t.toArray(new C4BV[0]);
            C4BV[] c4bvArr2 = (C4BV[]) Arrays.copyOf(c4bvArr, c4bvArr.length);
            this.L$0 = c03g;
            this.label = 1;
            obj = c4bvArr2.length == 0 ? C17700kr.A00 : new C126945yW(c4bvArr2).A00(this);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            c03g = (C03G) this.L$0;
            C0AX.A01(obj);
        }
        c03g.element = AnonymousClass177.A1T((Iterable) obj);
        Iterable<C57L> iterable = (Iterable) this.$accountItems.element;
        List list = this.$authData;
        for (C57L c57l : iterable) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("user_id", c57l.A03);
            mapA0w.put("auth_token", c57l.A02);
            String str6 = c57l.A01;
            switch (str6.hashCode()) {
                case -1479469166:
                    if (str6.equals("INSTAGRAM")) {
                        str = "Instagram";
                        break;
                    } else {
                        str = null;
                        break;
                    }
                case 69888:
                    str = "FRL";
                    if (!str6.equals("FRL")) {
                    }
                    break;
                case 30720907:
                    if (str6.equals("BARCELONA")) {
                        str = "Barcelona";
                        break;
                    }
                    break;
                case 1279756998:
                    if (str6.equals("FACEBOOK")) {
                        str = "Facebook";
                        break;
                    }
                    break;
            }
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            mapA0w.put("account_type", str);
            int iOrdinal2 = c57l.A06.ordinal();
            if (iOrdinal2 == 2) {
                str2 = "saved_accounts";
            } else if (iOrdinal2 == 0) {
                str2 = "active_account";
            } else {
                if (iOrdinal2 != 1 && iOrdinal2 != 3) {
                    throw C18N.A16();
                }
                str2 = "inactive_logged_in_accounts";
            }
            mapA0w.put("account_source", str2);
            switch (c57l.A05.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                    str3 = "Facebook";
                    break;
                case 5:
                case 6:
                    str3 = "Instagram";
                    break;
                case 7:
                case 9:
                default:
                    throw AnonymousClass001.A0P("Required value was null.");
                case 8:
                    str3 = "Barcelona";
                    break;
                case 10:
                case 11:
                    str3 = "Messenger";
                    break;
                case 12:
                    str3 = "Oculus";
                    break;
            }
            mapA0w.put("app_source", str3);
            AbstractC93744aC.A1M(new JSONObject(c57l.A00), AbstractC22351AkC.A00(469), mapA0w);
            list.add(mapA0w);
        }
        return C0Es.A00;
    }
}
