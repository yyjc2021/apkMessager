package com.fasterxml.jackson.datatype.guava.deser.multimap;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.LinkedListMultimap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC38111ku;
import p000X.AbstractC78133k5;
import p000X.AbstractC83613uS;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C4G6;
import p000X.C4LH;
import p000X.C4MV;
import p000X.C63862uu;
import p000X.C79333mP;
import p000X.C83703uc;
import p000X.C83723uf;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;

/* loaded from: classes10.dex */
public abstract class GuavaMultimapDeserializer extends StdDeserializer implements InterfaceC882849j {
    public static final List A00 = ImmutableList.m412of((Object) "copyOf", (Object) "create");
    public static final long serialVersionUID = 1;
    public final Method creatorMethod;
    public final JsonDeserializer elementDeserializer;
    public final AbstractC83623uT elementTypeDeserializer;
    public final AbstractC83613uS keyDeserializer;
    public final InterfaceC89324Ep nullProvider;
    public final boolean skipNullValues;
    public final C63862uu type;

    /* JADX WARN: Illegal instructions before constructor call */
    public GuavaMultimapDeserializer(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, AbstractC83623uT abstractC83623uT, C63862uu c63862uu) throws NoSuchMethodException, SecurityException {
        Method method;
        Class cls = c63862uu._class;
        if (cls == LinkedListMultimap.class || cls == C4LH.class || cls == C4G6.class) {
            method = null;
        } else {
            List list = A00;
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    try {
                        method = cls.getDeclaredMethod(AnonymousClass001.A0h(it), C4G6.class);
                    } catch (NoSuchMethodException unused) {
                    }
                    if (method != null) {
                        break;
                    }
                } else {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        try {
                            method = cls.getMethod(AnonymousClass001.A0h(it2), C4G6.class);
                        } catch (NoSuchMethodException unused2) {
                        }
                        if (method != null) {
                            break;
                        }
                    }
                }
            }
        }
        this(jsonDeserializer, abstractC83613uS, null, abstractC83623uT, c63862uu, method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ee, code lost:
    
        if (r7.A22() == r4) goto L63;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x010a -> B:61:0x00ea). Please report as a decompilation issue!!! */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4G6 A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
        Object objA0Q;
        Object objA0Q2;
        Object objA0Q3;
        boolean zA0r = c4mv.A0r(EnumC38931mE.A04);
        C4G6 c4g6A15 = A15();
        if (zA0r) {
            A01(abstractC78133k5, EnumC39391nP.A06);
            while (abstractC78133k5.A22() != EnumC39391nP.A02) {
                AbstractC83613uS abstractC83613uS = this.keyDeserializer;
                Object objA00 = abstractC83613uS != null ? abstractC83613uS.A00(c4mv, abstractC78133k5.A1p()) : abstractC78133k5.A1p();
                abstractC78133k5.A22();
                EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
                if (enumC39391nPA2C != EnumC39391nP.A05) {
                    if (enumC39391nPA2C == EnumC39391nP.A09) {
                        objA0Q2 = null;
                    } else {
                        AbstractC83623uT abstractC83623uT = this.elementTypeDeserializer;
                        JsonDeserializer jsonDeserializer = this.elementDeserializer;
                        objA0Q2 = abstractC83623uT != null ? jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT) : jsonDeserializer.A0P(abstractC78133k5, c4mv);
                    }
                    c4g6A15.Cjv(objA00, objA0Q2);
                } else {
                    while (abstractC78133k5.A22() != EnumC39391nP.A01) {
                        if (abstractC78133k5.A2C() == EnumC39391nP.A09) {
                            objA0Q3 = null;
                        } else {
                            AbstractC83623uT abstractC83623uT2 = this.elementTypeDeserializer;
                            JsonDeserializer jsonDeserializer2 = this.elementDeserializer;
                            objA0Q3 = abstractC83623uT2 != null ? jsonDeserializer2.A0Q(abstractC78133k5, c4mv, abstractC83623uT2) : jsonDeserializer2.A0P(abstractC78133k5, c4mv);
                        }
                        c4g6A15.Cjv(objA00, objA0Q3);
                    }
                }
            }
            Method method = this.creatorMethod;
            if (method != null) {
                try {
                    return (C4G6) method.invoke(null, c4g6A15);
                } catch (IllegalAccessException e) {
                    e = e;
                    String strA0b = AnonymousClass001.A0b(this.type, AnonymousClass001.A0n("Could not map to "));
                    while (e.getCause() != null) {
                        e = e.getCause();
                    }
                    throw new C79333mP(abstractC78133k5, strA0b, e);
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    String strA0b2 = AnonymousClass001.A0b(this.type, AnonymousClass001.A0n("Could not map to "));
                    while (e.getCause() != null) {
                        e = e.getCause();
                    }
                    throw new C79333mP(abstractC78133k5, strA0b2, e);
                } catch (InvocationTargetException e3) {
                    e = e3;
                    String strA0b3 = AnonymousClass001.A0b(this.type, AnonymousClass001.A0n("Could not map to "));
                    while (e.getCause() != null) {
                        e = e.getCause();
                    }
                    throw new C79333mP(abstractC78133k5, strA0b3, e);
                }
            }
        } else {
            EnumC39391nP enumC39391nPA2C2 = abstractC78133k5.A2C();
            EnumC39391nP enumC39391nP = EnumC39391nP.A03;
            if (enumC39391nPA2C2 == enumC39391nP) {
                AbstractC83613uS abstractC83613uS2 = this.keyDeserializer;
                Object objA002 = abstractC83613uS2 != null ? abstractC83613uS2.A00(c4mv, abstractC78133k5.A1p()) : abstractC78133k5.A1p();
                abstractC78133k5.A22();
                A01(abstractC78133k5, EnumC39391nP.A05);
                while (abstractC78133k5.A22() != EnumC39391nP.A01) {
                    if (abstractC78133k5.A2C() != EnumC39391nP.A09) {
                        AbstractC83623uT abstractC83623uT3 = this.elementTypeDeserializer;
                        JsonDeserializer jsonDeserializer3 = this.elementDeserializer;
                        objA0Q = abstractC83623uT3 != null ? jsonDeserializer3.A0Q(abstractC78133k5, c4mv, abstractC83623uT3) : jsonDeserializer3.A0P(abstractC78133k5, c4mv);
                    } else if (!this.skipNullValues) {
                        objA0Q = this.nullProvider.B2d(c4mv);
                    }
                    c4g6A15.Cjv(objA002, objA0Q);
                }
            } else {
                if (enumC39391nPA2C2 != EnumC39391nP.A02) {
                    A01(abstractC78133k5, EnumC39391nP.A06);
                }
                Method method2 = this.creatorMethod;
                if (method2 != null) {
                    try {
                        return (C4G6) method2.invoke(null, c4g6A15);
                    } catch (IllegalAccessException e4) {
                        e = e4;
                        String strA0b4 = AnonymousClass001.A0b(this.type, AnonymousClass001.A0n("Could not map to "));
                        while (e.getCause() != null) {
                            e = e.getCause();
                        }
                        throw new C79333mP(abstractC78133k5, strA0b4, e);
                    } catch (IllegalArgumentException e5) {
                        e = e5;
                        String strA0b5 = AnonymousClass001.A0b(this.type, AnonymousClass001.A0n("Could not map to "));
                        while (e.getCause() != null) {
                            e = e.getCause();
                        }
                        throw new C79333mP(abstractC78133k5, strA0b5, e);
                    } catch (InvocationTargetException e6) {
                        e = e6;
                        String strA0b6 = AnonymousClass001.A0b(this.type, AnonymousClass001.A0n("Could not map to "));
                        while (e.getCause() != null) {
                            e = e.getCause();
                        }
                        throw new C79333mP(abstractC78133k5, strA0b6, e);
                    }
                }
            }
        }
        return c4g6A15;
    }

    public static void A01(AbstractC78133k5 abstractC78133k5, EnumC39391nP enumC39391nP) throws C79333mP {
        if (abstractC78133k5.A19() == enumC39391nP) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Expecting ");
        sbA0k.append(enumC39391nP);
        sbA0k.append(" to start `MultiMap` value, found ");
        String strA0b = AnonymousClass001.A0b(abstractC78133k5.A2C(), sbA0k);
        C83703uc c83703ucA20 = abstractC78133k5.A20();
        C79333mP c79333mP = new C79333mP(strA0b, (Throwable) null);
        c79333mP._location = c83703ucA20;
        c79333mP.A00 = abstractC78133k5;
        throw c79333mP;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Map;
    }

    public abstract JsonDeserializer A14(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, InterfaceC89324Ep interfaceC89324Ep, AbstractC83623uT abstractC83623uT, C63862uu c63862uu, Method method);

    public abstract C4G6 A15();

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        AbstractC83613uS abstractC83613uSA0L = this.keyDeserializer;
        if (abstractC83613uSA0L == null) {
            abstractC83613uSA0L = c4mv.A0L(this.type._keyType);
        }
        JsonDeserializer jsonDeserializer = this.elementDeserializer;
        AbstractC38111ku abstractC38111ku = this.type._valueType;
        JsonDeserializer jsonDeserializerA0F = jsonDeserializer == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111ku) : c4mv.A0H(interfaceC56093Rvi, abstractC38111ku, jsonDeserializer);
        AbstractC83623uT abstractC83623uTA04 = this.elementTypeDeserializer;
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        return A14(jsonDeserializerA0F, abstractC83613uSA0L, A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA0F), abstractC83623uTA04, this.type, this.creatorMethod);
    }

    public GuavaMultimapDeserializer(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, InterfaceC89324Ep interfaceC89324Ep, AbstractC83623uT abstractC83623uT, C63862uu c63862uu, Method method) {
        boolean zA1W;
        super(c63862uu);
        this.type = c63862uu;
        this.keyDeserializer = abstractC83613uS;
        this.elementTypeDeserializer = abstractC83623uT;
        this.elementDeserializer = jsonDeserializer;
        this.creatorMethod = method;
        this.nullProvider = interfaceC89324Ep;
        if (interfaceC89324Ep == null) {
            zA1W = false;
        } else {
            zA1W = C18O.A1W(interfaceC89324Ep, C83723uf.A01);
        }
        this.skipNullValues = zA1W;
    }
}
