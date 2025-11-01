package p000X;

import android.util.Base64;
import com.facebook.flatbuffers.Flattenable;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeJNI;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.std.BooleanSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers$DoubleSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers$FloatSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntegerSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers$LongSerializer;
import com.fasterxml.jackson.databind.ser.std.StringSerializer;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC39481nm;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC91914Qt;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C38441lR;
import p000X.C4L4;
import p000X.C4MK;
import p000X.C4N7;
import p000X.C58482jf;
import p000X.C90714Ld;
import p000X.C91924Qw;
import p000X.InterfaceC39431ne;
import p000X.InterfaceC39441nf;

/* renamed from: X.4Ld */
/* loaded from: classes3.dex */
public final class C90714Ld extends C4N8 {
    public static boolean A00;
    public final JsonSerializer mCollectionSerializer;
    public boolean mHumanReadableFormatEnabled;
    public final C4L5 mJsonLogger;
    public static final ConcurrentMap A01 = new ConcurrentHashMap();
    public static final JsonSerializer A04 = new JsonSerializer() { // from class: com.facebook.common.json.FbSerializerProvider$2
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ((C4L4) obj).Cvg(c4mk, abstractC90784Lo);
        }
    };
    public static final JsonSerializer A06 = new JsonSerializer() { // from class: com.facebook.common.json.FbSerializerProvider$3
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            Object obj2 = (InterfaceC39431ne) obj;
            boolean z = obj2 instanceof Tree;
            if ((abstractC90784Lo instanceof C90714Ld) && ((C90714Ld) abstractC90784Lo).mHumanReadableFormatEnabled) {
                if (z) {
                    c4mk.A19(((Tree) obj2).toExpensiveHumanReadableDebugString());
                    return;
                }
            } else if (z) {
                ByteBuffer byteBufferSerializeTreeToByteBuffer = C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).serializeTreeToByteBuffer((Tree) obj2);
                byte[] bArr = new byte[byteBufferSerializeTreeToByteBuffer.limit()];
                byteBufferSerializeTreeToByteBuffer.get(bArr);
                c4mk.A1A(AbstractC10760Rg.A0Z("tree:", Base64.encodeToString(bArr, 2)));
                return;
            }
            C18960nH.A04(C90714Ld.class, AbstractC10760Rg.A0V("Use of deprecated flatbuffer infra: model type tag ", ((TreeJNI) obj2).getTypeTag()));
        }
    };
    public static final JsonSerializer A03 = new JsonSerializer() { // from class: com.facebook.common.json.FbSerializerProvider$4
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ByteBuffer byteBufferSerializeTreeToByteBuffer = C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).serializeTreeToByteBuffer((Tree) ((InterfaceC39441nf) obj));
            byte[] bArr = new byte[byteBufferSerializeTreeToByteBuffer.limit()];
            byteBufferSerializeTreeToByteBuffer.get(bArr);
            c4mk.A1A(Base64.encodeToString(bArr, 2));
        }
    };
    public static final JsonSerializer A02 = new JsonSerializer() { // from class: com.facebook.common.json.FbSerializerProvider$5
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            c4mk.A1A(((Enum) obj).name());
        }
    };
    public static final JsonSerializer A05 = new JsonSerializer() { // from class: com.facebook.common.json.FbSerializerProvider$6
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
            String strA27;
            Map map = (Map) obj;
            c4mk.A0m();
            for (Object obj2 : map.keySet()) {
                if (obj2 instanceof String) {
                    strA27 = (String) obj2;
                } else {
                    if (!(obj2 instanceof Enum)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        AnonymousClass001.A1D(obj2, "Non-string, non-enum key (", sbA0k);
                        C91924Qw c91924Qw = new C91924Qw(AnonymousClass001.A0e(") found in map.", sbA0k), (Throwable) null);
                        c91924Qw._location = null;
                        c91924Qw.A00 = null;
                        throw c91924Qw;
                    }
                    AbstractC91914Qt abstractC91914QtA0S = c4mk.A0S();
                    Preconditions.checkNotNull(abstractC91914QtA0S);
                    C38441lR c38441lRA09 = abstractC91914QtA0S.A09();
                    StringWriter stringWriter = new StringWriter();
                    C4MK c4mkA04 = c38441lRA09.A04(stringWriter);
                    ((C4N7) c4mkA04).A01 = c4mk.A0S();
                    c4mkA04.A0X(obj2);
                    c4mkA04.flush();
                    AbstractC78133k5 abstractC78133k5A05 = c38441lRA09.A05(stringWriter.toString());
                    strA27 = abstractC78133k5A05.A27();
                    if (strA27 == null || abstractC78133k5A05.A22() != null) {
                        C91924Qw c91924Qw2 = new C91924Qw(AnonymousClass001.A0Z(stringWriter, "Tried to use json as map key, but it is not a string: ", AnonymousClass001.A0k()), (Throwable) null);
                        c91924Qw2._location = null;
                        c91924Qw2.A00 = null;
                        throw c91924Qw2;
                    }
                }
                c4mk.A16(strA27);
                c4mk.A0X(map.get(obj2));
            }
            c4mk.A0j();
        }
    };

    public C90714Ld(C4L5 c4l5, C38791m0 c38791m0, AbstractC90784Lo abstractC90784Lo, C4Ue c4Ue, boolean z) {
        super(c38791m0, abstractC90784Lo, c4Ue);
        this.mCollectionSerializer = new JsonSerializer() { // from class: com.facebook.common.json.FbSerializerProvider$1
            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo2, Object obj) {
                AbstractC39481nm.A08(c4mk, abstractC90784Lo2, (Collection) obj);
            }
        };
        this.mJsonLogger = c4l5;
        if (!A00) {
            ConcurrentMap concurrentMap = A01;
            concurrentMap.put(String.class, new StringSerializer());
            concurrentMap.put(Integer.class, new NumberSerializers$IntegerSerializer(EnumC39101mb.INT, Integer.class, "integer"));
            concurrentMap.put(Long.class, new NumberSerializers$LongSerializer(EnumC39101mb.LONG, Long.class, "integer"));
            concurrentMap.put(Boolean.class, new BooleanSerializer(false));
            concurrentMap.put(Float.class, new NumberSerializers$FloatSerializer());
            concurrentMap.put(Double.class, new NumberSerializers$DoubleSerializer(EnumC39101mb.DOUBLE, Double.class, "number"));
            A00 = true;
        }
        this.mHumanReadableFormatEnabled = z;
    }

    public static void A02(JsonSerializer jsonSerializer, Class cls) {
        A01.putIfAbsent(cls, jsonSerializer);
    }

    @Override // p000X.AbstractC90784Lo
    public JsonSerializer A0R(Class cls) throws ClassNotFoundException {
        JsonSerializer jsonSerializerA0T;
        ConcurrentMap concurrentMap = A01;
        JsonSerializer jsonSerializer = (JsonSerializer) concurrentMap.get(cls);
        if (jsonSerializer == null) {
            if (InterfaceC39431ne.class.isAssignableFrom(cls)) {
                jsonSerializer = A06;
            } else {
                if (InterfaceC39441nf.class.isAssignableFrom(cls)) {
                    return A03;
                }
                if (C4L4.class.isAssignableFrom(cls)) {
                    jsonSerializer = A04;
                } else if (cls.isEnum()) {
                    jsonSerializer = A02;
                } else {
                    if (Collection.class.isAssignableFrom(cls)) {
                        concurrentMap.put(cls, this.mCollectionSerializer);
                        return this.mCollectionSerializer;
                    }
                    if (Map.class.isAssignableFrom(cls)) {
                        jsonSerializer = A05;
                    } else {
                        try {
                            try {
                                Class.forName(AbstractC10760Rg.A0Z(cls.getName().replace('$', '_'), "Serializer"));
                            } catch (ClassNotFoundException unused) {
                            }
                        } catch (ClassNotFoundException unused2) {
                            Class.forName(cls.getName().concat("$Serializer"));
                        }
                        jsonSerializer = (JsonSerializer) concurrentMap.get(cls);
                        if (jsonSerializer == null) {
                            if (Flattenable.class.isAssignableFrom(cls)) {
                                C18960nH.A0D(C90714Ld.class, "Serializing a FlatBuffer based object to Json: %s", cls.toString());
                            }
                            try {
                                jsonSerializerA0T = super.A0R(cls);
                            } catch (NoClassDefFoundError unused3) {
                                jsonSerializerA0T = super.A0T(cls);
                            }
                            concurrentMap.put(cls, jsonSerializerA0T);
                            if (this.mJsonLogger != null) {
                                cls.toString();
                            }
                            return jsonSerializerA0T;
                        }
                    }
                }
            }
            concurrentMap.put(cls, jsonSerializer);
        }
        return jsonSerializer;
    }
}
