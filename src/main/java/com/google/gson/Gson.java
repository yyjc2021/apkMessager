package com.google.gson;

import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import dalvik.annotation.optimization.NeverInline;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p000X.AbstractC10760Rg;
import p000X.AbstractC1286364i;
import p000X.AbstractC165637oT;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC53263Q9p;
import p000X.AbstractC83773um;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RG;
import p000X.C1286464j;
import p000X.C1286564k;
import p000X.C179858ct;
import p000X.C50885OgM;
import p000X.C51981PQq;
import p000X.C51988PQx;
import p000X.C51989PQy;
import p000X.C51991PRg;
import p000X.C52131Pcf;
import p000X.C52327Pki;
import p000X.C54635REr;
import p000X.C54636REs;
import p000X.C54637REt;
import p000X.C54638REu;
import p000X.C54639REx;
import p000X.C54640REy;
import p000X.C79503mi;
import p000X.InterfaceC55584Rkr;
import p000X.InterfaceC55755Rnz;
import p000X.InterfaceC55756Ro0;
import p000X.PR0;
import p000X.PR2;
import p000X.PR6;
import p000X.PR9;
import p000X.PRL;
import p000X.PdO;
import p000X.PdR;
import p000X.PjL;
import p000X.PjM;
import p000X.QDR;
import p000X.QPd;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Gson {
    public final InterfaceC55584Rkr A00;
    public final InterfaceC55755Rnz A01;
    public final InterfaceC55755Rnz A02;
    public final C54640REy A03;
    public final List A04;
    public final List A05;
    public final List A06;
    public final List A07;
    public final Map A08;
    public final boolean A09;
    public final boolean A0A;
    public final QPd A0B;
    public final C54637REt A0C;
    public final ThreadLocal A0D;
    public final ConcurrentMap A0E;
    public static final InterfaceC55584Rkr A0F = PjL.A00;
    public static final InterfaceC55755Rnz A0H = PjM.A00;
    public static final InterfaceC55755Rnz A0G = PjM.A01;

    public Gson(InterfaceC55584Rkr interfaceC55584Rkr, PdR pdR, InterfaceC55755Rnz interfaceC55755Rnz, InterfaceC55755Rnz interfaceC55755Rnz2, C54640REy c54640REy, List list, List list2, List list3, List list4, Map map, boolean z, boolean z2) {
        InterfaceC55756Ro0 c54638REu;
        this.A0D = new ThreadLocal();
        this.A0E = AbstractC50863Ofy.A15();
        this.A03 = c54640REy;
        this.A00 = interfaceC55584Rkr;
        this.A08 = map;
        QPd qPd = new QPd();
        qPd.A01 = map;
        qPd.A02 = true;
        qPd.A00 = list4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = qPd;
        this.A0A = z;
        this.A09 = z2;
        this.A04 = list;
        this.A05 = list2;
        this.A02 = interfaceC55755Rnz;
        this.A01 = interfaceC55755Rnz2;
        this.A07 = list4;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(AbstractC1286364i.A0d);
        InterfaceC55756Ro0 interfaceC55756Ro0 = PR9.A02;
        arrayListA0t.add(interfaceC55755Rnz == PjM.A00 ? PR9.A02 : new C54638REu(interfaceC55755Rnz, 1));
        arrayListA0t.add(c54640REy);
        arrayListA0t.addAll(list3);
        arrayListA0t.add(AbstractC1286364i.A0i);
        arrayListA0t.add(AbstractC1286364i.A0c);
        arrayListA0t.add(AbstractC1286364i.A0U);
        arrayListA0t.add(AbstractC1286364i.A0V);
        arrayListA0t.add(AbstractC1286364i.A0f);
        TypeAdapter c51988PQx = pdR == PdR.A00 ? AbstractC1286364i.A0I : new C51988PQx();
        arrayListA0t.add(new C1286564k(c51988PQx, Long.TYPE, Long.class));
        arrayListA0t.add(new C1286564k(new PR0(this, 0), Double.TYPE, Double.class));
        arrayListA0t.add(new C1286564k(new PR0(this, 1), Float.TYPE, Float.class));
        InterfaceC55756Ro0 interfaceC55756Ro02 = C51989PQy.A01;
        if (interfaceC55755Rnz2 == PjM.A01) {
            c54638REu = C51989PQy.A01;
        } else {
            C51989PQy c51989PQy = new C51989PQy();
            c51989PQy.A00 = interfaceC55755Rnz2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c54638REu = new C54638REu(c51989PQy, 0);
        }
        arrayListA0t.add(c54638REu);
        arrayListA0t.add(AbstractC1286364i.A0S);
        arrayListA0t.add(AbstractC1286364i.A0Q);
        arrayListA0t.add(new C50885OgM(new C1286464j(new PR0(c51988PQx, 2)), AtomicLong.class, 0));
        arrayListA0t.add(new C50885OgM(new C1286464j(new PR0(c51988PQx, 3)), AtomicLongArray.class, 0));
        arrayListA0t.add(AbstractC1286364i.A0R);
        arrayListA0t.add(AbstractC1286364i.A0X);
        arrayListA0t.add(AbstractC1286364i.A0h);
        arrayListA0t.add(AbstractC1286364i.A0g);
        arrayListA0t.add(new C50885OgM(AbstractC1286364i.A03, BigDecimal.class, 0));
        arrayListA0t.add(new C50885OgM(AbstractC1286364i.A04, BigInteger.class, 0));
        arrayListA0t.add(new C50885OgM(AbstractC1286364i.A0G, C52327Pki.class, 0));
        arrayListA0t.add(AbstractC1286364i.A0k);
        arrayListA0t.add(AbstractC1286364i.A0j);
        arrayListA0t.add(AbstractC1286364i.A0l);
        arrayListA0t.add(AbstractC1286364i.A0Z);
        arrayListA0t.add(AbstractC1286364i.A0e);
        arrayListA0t.add(AbstractC1286364i.A0b);
        arrayListA0t.add(AbstractC1286364i.A0T);
        arrayListA0t.add(PR6.A01);
        arrayListA0t.add(AbstractC1286364i.A0W);
        if (QDR.A03) {
            arrayListA0t.add(QDR.A02);
            arrayListA0t.add(QDR.A00);
            arrayListA0t.add(QDR.A01);
        }
        arrayListA0t.add(PR2.A02);
        arrayListA0t.add(AbstractC1286364i.A0Y);
        C54635REr c54635REr = new C54635REr();
        c54635REr.A00 = qPd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t.add(c54635REr);
        C54636REs c54636REs = new C54636REs();
        c54636REs.A00 = qPd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t.add(c54636REs);
        C54637REt c54637REt = new C54637REt();
        c54637REt.A00 = qPd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C = c54637REt;
        arrayListA0t.add(c54637REt);
        arrayListA0t.add(AbstractC1286364i.A0a);
        C54639REx c54639REx = new C54639REx();
        c54639REx.A01 = qPd;
        c54639REx.A00 = interfaceC55584Rkr;
        c54639REx.A02 = c54640REy;
        c54639REx.A03 = c54637REt;
        c54639REx.A04 = list4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t.add(c54639REx);
        this.A06 = Collections.unmodifiableList(arrayListA0t);
    }

    public static Class A00(Class cls) {
        if (cls == Integer.TYPE) {
            cls = Integer.class;
        } else if (cls == Float.TYPE) {
            cls = Float.class;
        } else if (cls == Byte.TYPE) {
            cls = Byte.class;
        } else if (cls == Double.TYPE) {
            cls = Double.class;
        } else if (cls == Long.TYPE) {
            cls = Long.class;
        } else if (cls == Character.TYPE) {
            cls = Character.class;
        } else if (cls == Boolean.TYPE) {
            cls = Boolean.class;
        } else if (cls == Short.TYPE) {
            cls = Short.class;
        } else if (cls == Void.TYPE) {
            cls = Void.class;
        }
        return cls;
    }

    public static Object A01(Gson gson, TypeToken typeToken, JsonReader jsonReader) {
        boolean z = jsonReader.A08;
        boolean z2 = true;
        jsonReader.A08 = true;
        try {
            try {
                try {
                    try {
                        jsonReader.A0K();
                        z2 = false;
                        return gson.A04(typeToken).read(jsonReader);
                    } catch (IOException e) {
                        throw new C79503mi(e);
                    } catch (IllegalStateException e2) {
                        throw new C79503mi(e2);
                    }
                } catch (AssertionError e3) {
                    throw AbstractC53263Q9p.A00(AbstractC10760Rg.A1C("AssertionError (GSON 2.10.1): ", e3), e3);
                }
            } catch (EOFException e4) {
                if (!z2) {
                    throw new C79503mi(e4);
                }
                jsonReader.A08 = z;
                return null;
            }
        } finally {
            jsonReader.A08 = z;
        }
    }

    private Object A02(TypeToken typeToken, String str) {
        if (str == null) {
            return null;
        }
        JsonReader jsonReader = new JsonReader(new StringReader(str));
        jsonReader.A08 = false;
        Object objA01 = A01(this, typeToken, jsonReader);
        if (objA01 == null) {
            return objA01;
        }
        try {
            if (jsonReader.A0K() != C0RG.A1O) {
                throw new C79503mi("JSON document was not fully consumed.");
            }
            return objA01;
        } catch (C52131Pcf e) {
            throw new C79503mi(e);
        } catch (IOException e2) {
            throw new C51981PQq(e2);
        }
    }

    public TypeAdapter A03(InterfaceC55756Ro0 interfaceC55756Ro0, TypeToken typeToken) {
        List<InterfaceC55756Ro0> list = this.A06;
        if (!list.contains(interfaceC55756Ro0)) {
            interfaceC55756Ro0 = this.A0C;
        }
        boolean z = false;
        for (InterfaceC55756Ro0 interfaceC55756Ro02 : list) {
            if (z) {
                TypeAdapter typeAdapterCreate = interfaceC55756Ro02.create(this, typeToken);
                if (typeAdapterCreate != null) {
                    return typeAdapterCreate;
                }
            } else if (interfaceC55756Ro02 == interfaceC55756Ro0) {
                z = true;
            }
        }
        throw AnonymousClass002.A05(typeToken, "GSON cannot serialize ", AnonymousClass001.A0k());
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x005e, code lost:
    
        if (r4 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0060, code lost:
    
        r6.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0063, code lost:
    
        if (r1 == null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0065, code lost:
    
        if (r4 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0067, code lost:
    
        r7.putAll(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x006a, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x007c, code lost:
    
        throw p000X.AnonymousClass002.A05(r9, "GSON (2.10.1) cannot handle ", p000X.AnonymousClass001.A0k());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TypeAdapter A04(TypeToken typeToken) {
        AbstractC83773um.A00(typeToken, "type must not be null");
        ConcurrentMap concurrentMap = this.A0E;
        TypeAdapter typeAdapter = (TypeAdapter) concurrentMap.get(typeToken);
        if (typeAdapter == null) {
            ThreadLocal threadLocal = this.A0D;
            Map mapA0w = (Map) threadLocal.get();
            if (mapA0w == null) {
                mapA0w = AnonymousClass001.A0w();
                threadLocal.set(mapA0w);
            } else {
                typeAdapter = (TypeAdapter) mapA0w.get(typeToken);
                boolean z = typeAdapter != null;
            }
            try {
                PRL prl = new PRL();
                mapA0w.put(typeToken, prl);
                Iterator it = this.A06.iterator();
                TypeAdapter typeAdapterCreate = null;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    typeAdapterCreate = ((InterfaceC55756Ro0) it.next()).create(this, typeToken);
                    if (typeAdapterCreate != null) {
                        if (prl.A00 != null) {
                            throw AnonymousClass001.A0J("Delegate is already set");
                        }
                        prl.A00 = typeAdapterCreate;
                        mapA0w.put(typeToken, typeAdapterCreate);
                    }
                }
            } finally {
            }
        }
        return typeAdapter;
    }

    public Object A05(JsonElement jsonElement, Class cls) {
        return A00(cls).cast(jsonElement == null ? null : A01(this, new TypeToken(cls), new C51991PRg(jsonElement)));
    }

    public Object A06(String str, Class cls) {
        return A00(cls).cast(A02(new TypeToken(cls), str));
    }

    @NeverInline
    public Object A07(String str, Type type) {
        return A02(new TypeToken(type), str);
    }

    public String A08(Object obj) {
        if (obj != null) {
            return A09(obj, obj.getClass());
        }
        C179858ct c179858ct = C179858ct.A00;
        StringWriter stringWriter = new StringWriter();
        try {
            JsonWriter jsonWriter = new JsonWriter(stringWriter instanceof Writer ? stringWriter : new PdO(stringWriter));
            boolean z = this.A09;
            jsonWriter.A01 = z;
            jsonWriter.A02 = false;
            boolean z2 = this.A0A;
            jsonWriter.A03 = z2;
            jsonWriter.A02 = true;
            jsonWriter.A01 = z;
            jsonWriter.A03 = z2;
            try {
                try {
                    AbstractC1286364i.A0F.write(jsonWriter, c179858ct);
                    return stringWriter.toString();
                } catch (IOException e) {
                    throw new C51981PQq(e);
                } catch (AssertionError e2) {
                    throw AbstractC53263Q9p.A00(AbstractC10760Rg.A1C("AssertionError (GSON 2.10.1): ", e2), e2);
                }
            } finally {
                jsonWriter.A02 = false;
                jsonWriter.A01 = z;
                jsonWriter.A03 = z2;
            }
        } catch (IOException e3) {
            throw new C51981PQq(e3);
        }
    }

    public String A09(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        try {
            JsonWriter jsonWriter = new JsonWriter(stringWriter instanceof Writer ? stringWriter : new PdO(stringWriter));
            boolean z = this.A09;
            jsonWriter.A01 = z;
            jsonWriter.A02 = false;
            boolean z2 = this.A0A;
            jsonWriter.A03 = z2;
            TypeAdapter typeAdapterA0k = AbstractC50864Ofz.A0k(this, type);
            boolean z3 = jsonWriter.A02;
            jsonWriter.A02 = true;
            boolean z4 = jsonWriter.A01;
            jsonWriter.A01 = z;
            boolean z5 = jsonWriter.A03;
            jsonWriter.A03 = z2;
            try {
                try {
                    try {
                        typeAdapterA0k.write(jsonWriter, obj);
                        return stringWriter.toString();
                    } catch (IOException e) {
                        throw new C51981PQq(e);
                    }
                } catch (AssertionError e2) {
                    throw AbstractC53263Q9p.A00(AbstractC10760Rg.A1C("AssertionError (GSON 2.10.1): ", e2), e2);
                }
            } finally {
                jsonWriter.A02 = z3;
                jsonWriter.A01 = z4;
                jsonWriter.A03 = z5;
            }
        } catch (IOException e3) {
            throw new C51981PQq(e3);
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{serializeNulls:");
        sbA0k.append(this.A0A);
        sbA0k.append(",factories:");
        sbA0k.append(this.A06);
        sbA0k.append(",instanceCreators:");
        return AbstractC165637oT.A0v(this.A0B, sbA0k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Gson() {
        C54640REy c54640REy = C54640REy.A02;
        InterfaceC55584Rkr interfaceC55584Rkr = A0F;
        Map mapEmptyMap = Collections.emptyMap();
        this(interfaceC55584Rkr, PdR.A00, A0H, A0G, c54640REy, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), mapEmptyMap, false, true);
    }
}
