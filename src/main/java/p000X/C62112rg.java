package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2rg */
/* loaded from: classes2.dex */
public class C62112rg implements C0JZ {
    public C63082tI A00;
    public boolean A01;

    public static void A00(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2, C62112rg c62112rg) {
        abstractC09640Lv.A01(anonymousClass088, "click_attribution");
        abstractC09640Lv2.A02(abstractC09640Lv, "click");
        c62112rg.A7h(abstractC09640Lv2, "action_context");
        c62112rg.Beo();
    }

    public static void A01(AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2, C62112rg c62112rg) {
        c62112rg.A7h(abstractC09640Lv, "surface");
        c62112rg.A7h(abstractC09640Lv2, "target");
    }

    public static void A02(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, C51b c51b, InterfaceC36423HSd interfaceC36423HSd) {
        c62112rg.A7h(abstractC09640Lv, AbstractC93724aA.A00(200));
        c62112rg.A69("ui_section", Integer.valueOf(GER.A00(FN9.A00.A01(c51b, interfaceC36423HSd))));
    }

    public static void A03(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, Object obj) {
        c62112rg.A7h(abstractC09640Lv, "event_data");
        c62112rg.A6X("page_id", Long.valueOf(Long.parseLong(((FbUserSessionImpl) obj).A00)));
        c62112rg.Beo();
    }

    @NeverInline
    public static void A04(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, String str) {
        c62112rg.A7h(abstractC09640Lv, "event_data");
        c62112rg.A6X("page_id", Long.valueOf(Long.parseLong(str)));
        c62112rg.Beo();
    }

    @NeverInline
    public static void A05(C62112rg c62112rg, Object obj) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) obj;
        c62112rg.A6X("page_id", Long.valueOf(Long.parseLong(fbUserSessionImpl.A00)));
        c62112rg.A6X("admin_id", Long.valueOf(Long.parseLong(fbUserSessionImpl.A01)));
    }

    @NeverInline
    public static void A06(C62112rg c62112rg, String str) {
        c62112rg.A7f(AbstractC76793hO.A00(30), str);
    }

    @NeverInline
    public static void A07(C62112rg c62112rg, String str, int i) {
        c62112rg.A69(str, Integer.valueOf(i));
    }

    private void A08(C066006y c066006y, Collection collection) {
        C06T c06tA0D;
        Map map;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                if (next instanceof AnonymousClass089) {
                    next = AnonymousClass089.A00((AnonymousClass089) next);
                }
                if (!(next instanceof Number) && !(next instanceof Boolean) && !(next instanceof String)) {
                    if (next instanceof Map) {
                        c06tA0D = c066006y.A0D();
                        map = (Map) next;
                    } else if (next instanceof Collection) {
                        A08(c066006y.A0C(), (Collection) next);
                    } else if (next instanceof AbstractC09640Lv) {
                        c06tA0D = c066006y.A0D();
                        map = ((AbstractC09640Lv) next).A00;
                    } else {
                        if (!(next instanceof AnonymousClass088)) {
                            throw AbstractC10760Rg.A06("Unsupported type: ", next.toString());
                        }
                        Object value = ((AnonymousClass088) next).getValue();
                        if (!(value instanceof String) && !(value instanceof Number)) {
                            throw AbstractC10760Rg.A04("Enum type expects String and Number, but got: ", next.toString());
                        }
                        next = value;
                    }
                    A09(c06tA0D, map);
                }
                C066006y.A00(c066006y, next);
            }
        }
    }

    private void A09(C06T c06t, Map map) {
        C06T c06tA0D;
        Map map2;
        synchronized (map) {
            for (Object obj : map.keySet()) {
                Object objA00 = map.get(obj);
                if (objA00 != null) {
                    String string = obj.toString();
                    if (obj instanceof AnonymousClass088) {
                        string = ((AnonymousClass088) obj).getValue().toString();
                    }
                    if (TextUtils.isEmpty(string)) {
                        continue;
                    } else {
                        if (objA00 instanceof AnonymousClass089) {
                            objA00 = AnonymousClass089.A00((AnonymousClass089) objA00);
                        }
                        if (objA00 instanceof Number) {
                            C06T.A00(c06t, (Number) objA00, string);
                        } else if (objA00 instanceof Boolean) {
                            C06T.A00(c06t, (Boolean) objA00, string);
                        } else if (objA00 instanceof String) {
                            C06T.A00(c06t, (String) objA00, string);
                        } else {
                            if (objA00 instanceof Map) {
                                c06tA0D = c06t.A0D(string);
                                map2 = (Map) objA00;
                            } else if (objA00 instanceof Collection) {
                                A08(c06t.A0C(string), (Collection) objA00);
                            } else if (objA00 instanceof AbstractC09640Lv) {
                                c06tA0D = c06t.A0D(string);
                                map2 = ((AbstractC09640Lv) objA00).A00;
                            } else {
                                if (!(objA00 instanceof AnonymousClass088)) {
                                    throw AbstractC10760Rg.A06("Unsupported type: ", obj.toString());
                                }
                                Object value = ((AnonymousClass088) objA00).getValue();
                                if (value instanceof String) {
                                    C06T.A00(c06t, (String) value, string);
                                } else {
                                    if (!(value instanceof Number)) {
                                        throw AbstractC10760Rg.A04("Enum type expects String and Number, but got: ", objA00.toString());
                                    }
                                    C06T.A00(c06t, (Number) value, string);
                                }
                            }
                            A09(c06tA0D, map2);
                        }
                    }
                }
            }
        }
    }

    public static void A0A(Object obj, String str) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) obj, C1OD.A02, str);
        if (c62112rgA00.isSampled()) {
            c62112rgA00.Beo();
        }
    }

    public final void A0B() {
        A5q(C2KL.ONE_PX_IMPRESSION, "event_type");
    }

    public final void A0C() {
        A5q(C2KL.SINGLE_CLICK, "event_type");
    }

    public final void A0D(String str) {
        A5N(str, Boolean.TRUE);
    }

    public final void A0E(String str) {
        A5N(str, Boolean.FALSE);
    }

    public final void A0F(String str) {
        A69(str, 0);
    }

    public final void A0G(String str) {
        A69(str, 5);
    }

    public final void A0H(String str) {
        A69(str, 1);
    }

    public final void A0I(String str) {
        A69(str, 2);
    }

    public final void A0J(String str) {
        A6X(str, C18O.A0Z());
    }

    public void A0K(String str, Float f) {
        if (this instanceof C1NG) {
            return;
        }
        this.A00.A0C(str, f);
    }

    public void A0L(String str, Object obj) {
        C63082tI c63082tI;
        String str2;
        if (this instanceof C1NG) {
            return;
        }
        if (obj == null) {
            c63082tI = this.A00;
            str2 = null;
        } else {
            if (obj instanceof Number) {
                this.A00.A0C(str, (Number) obj);
                return;
            }
            if (!(obj instanceof String)) {
                if (obj instanceof Map) {
                    A6Z(str, (Map) obj);
                    return;
                } else if (obj instanceof Set) {
                    A7a(str, (Set) obj);
                    return;
                } else {
                    if (!(obj instanceof List)) {
                        throw AbstractC10760Rg.A06("Unsupported type: ", obj.toString());
                    }
                    A7u(str, (List) obj);
                    return;
                }
            }
            c63082tI = this.A00;
            str2 = (String) obj;
        }
        c63082tI.A0D(str, str2);
    }

    @Override // p000X.C0JZ
    public void A5N(String str, Boolean bool) {
        this.A00.A0B(str, bool);
    }

    @Override // p000X.C0JZ
    public void A5g(String str, Double d) {
        if (this instanceof C1NG) {
            return;
        }
        this.A00.A0C(str, d);
    }

    @Override // p000X.C0JZ
    public void A5q(AnonymousClass088 anonymousClass088, String str) {
        C63082tI c63082tI;
        String str2;
        if (anonymousClass088 == null) {
            c63082tI = this.A00;
            str2 = null;
        } else {
            Object value = anonymousClass088.getValue();
            if (!(value instanceof String)) {
                if (!(value instanceof Number)) {
                    throw AbstractC10760Rg.A04("Enum type expects String or Number, but got: ", value.toString());
                }
                this.A00.A0C(str, (Number) value);
                return;
            }
            c63082tI = this.A00;
            str2 = (String) value;
        }
        c63082tI.A0D(str, str2);
    }

    @Override // p000X.C0JZ
    public void A69(String str, Integer num) {
        this.A00.A0C(str, num);
    }

    @Override // p000X.C0JZ
    public void A6X(String str, Long l) {
        this.A00.A0C(str, l);
    }

    @Override // p000X.C0JZ
    public void A6Z(String str, Map map) {
        if (map == null) {
            this.A00.A0D(str, null);
        } else {
            A09(this.A00.A07().A0D(str), map);
        }
    }

    @Override // p000X.C0JZ
    public void A7X(AnonymousClass089 anonymousClass089, String str) {
        if (anonymousClass089 == null) {
            this.A00.A0D(str, null);
        } else {
            A0L(str, AnonymousClass089.A00(anonymousClass089));
        }
    }

    @Override // p000X.C0JZ
    public void A7a(String str, Set set) {
        if (this instanceof C1NG) {
            return;
        }
        if (set == null) {
            this.A00.A0D(str, null);
        } else {
            A08(this.A00.A07().A0C(str), set);
        }
    }

    @Override // p000X.C0JZ
    public void A7f(String str, String str2) {
        this.A00.A0D(str, str2);
    }

    @Override // p000X.C0JZ
    public void A7h(AbstractC09640Lv abstractC09640Lv, String str) {
        if (abstractC09640Lv == null) {
            this.A00.A0D(str, null);
        } else {
            A6Z(str, abstractC09640Lv.A00);
        }
    }

    @Override // p000X.C0JZ
    public void A7u(String str, List list) {
        if (list == null) {
            this.A00.A0D(str, null);
        } else {
            A08(this.A00.A07().A0C(str), list);
        }
    }

    @Override // p000X.C0JZ
    public synchronized void Beo() {
        if (this.A01) {
            throw AnonymousClass001.A0T("You are trying to log an event that has already been logged, please acquire a new event with your event's USL Factory.");
        }
        C63082tI c63082tI = this.A00;
        c63082tI.A03 = C1SA.A00(C0RG.A00) | c63082tI.A03;
        this.A00.A09();
        this.A01 = true;
    }

    @Override // p000X.C0JZ
    public boolean isSampled() {
        return this.A00.A0F();
    }
}
