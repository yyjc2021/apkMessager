package p000X;

import android.util.Base64;
import com.facebook.common.json.ImmutableListDeserializer;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.Tree;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.1nm */
/* loaded from: classes2.dex */
public abstract class AbstractC39481nm {
    public static ImmutableList A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Class cls) {
        if (abstractC78133k5.A19() == EnumC39391nP.A09) {
            return ImmutableList.m410of();
        }
        ImmutableListDeserializer immutableListDeserializer = new ImmutableListDeserializer();
        immutableListDeserializer.A02 = cls;
        immutableListDeserializer.A00 = null;
        immutableListDeserializer.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return (ImmutableList) immutableListDeserializer.A0P(abstractC78133k5, c4mv);
    }

    public static ImmutableList A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Class cls) {
        return A00(abstractC78133k5, c4mv, cls);
    }

    public static Object A02(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC38111ku abstractC38111ku) {
        if (abstractC78133k5.A19() != EnumC39391nP.A09) {
            return ((C37991kY) abstractC78133k5.A1k()).A0b(c4mv, abstractC38111ku).A0P(abstractC78133k5, c4mv);
        }
        abstractC78133k5.A2B();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Type type) {
        AbstractC38111ku abstractC38111kuA0A;
        if (abstractC78133k5.A19() == EnumC39391nP.A09) {
            abstractC78133k5.A2B();
            return null;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (ImmutableList.class.isAssignableFrom(cls)) {
                Preconditions.checkState(actualTypeArguments.length == 1);
                AbstractC38111ku abstractC38111kuA0A2 = C38101kt.A08.A0A(actualTypeArguments[0]);
                C38131kw c38131kw = C4F1.A00;
                TypeVariable[] typeParameters = cls.getTypeParameters();
                abstractC38111kuA0A = new C83823us(cls.getSuperclass() == null ? null : C38101kt.A05, abstractC38111kuA0A2, (typeParameters == null || typeParameters.length != 1) ? C38131kw.A00 : C38131kw.A01(abstractC38111kuA0A2, cls), cls, null, null, null, false);
            } else {
                abstractC38111kuA0A = C38101kt.A08.A0A(type);
            }
        }
        return A02(abstractC78133k5, c4mv, abstractC38111kuA0A);
    }

    public static String A04(AbstractC78133k5 abstractC78133k5) {
        if (abstractC78133k5.A19() == EnumC39391nP.A09) {
            abstractC78133k5.A2B();
            return null;
        }
        String strA24 = abstractC78133k5.A24();
        if (strA24 == null) {
            throw new C79393mV(abstractC78133k5.A1h(), "Failed to read text from Json stream");
        }
        return strA24;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        boolean z;
        String strName;
        if (obj != null) {
            Class<?> cls = obj.getClass();
            if (abstractC90784Lo instanceof C90714Ld) {
                z = ((C90714Ld) abstractC90784Lo).mHumanReadableFormatEnabled;
            }
            boolean z2 = obj instanceof Tree;
            if (z && z2) {
                c4mk.A19(((Tree) obj).toExpensiveHumanReadableDebugString());
                return;
            }
            if (InterfaceC39431ne.class.isAssignableFrom(cls)) {
                Preconditions.checkArgument(z2);
                Tree tree = (Tree) obj;
                int typeTag = tree.getTypeTag();
                if (!z2) {
                    C18960nH.A0G("AutoGenJsonHelper", "Use of deprecated flatbuffer infra");
                    return;
                }
                ByteBuffer byteBufferSerializeTreeToByteBuffer = C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).serializeTreeToByteBuffer(tree);
                byte[] bArr = new byte[byteBufferSerializeTreeToByteBuffer.limit()];
                byteBufferSerializeTreeToByteBuffer.get(bArr);
                strName = AbstractC10760Rg.A0k("tree:", StringFormatUtil.formatStrLocaleSafe("type_tag:%08x;", Integer.valueOf(typeTag)), Base64.encodeToString(bArr, 2));
            } else if (InterfaceC39441nf.class.isAssignableFrom(cls)) {
                ByteBuffer byteBufferSerializeTreeToByteBuffer2 = C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).serializeTreeToByteBuffer((Tree) obj);
                byte[] bArr2 = new byte[byteBufferSerializeTreeToByteBuffer2.limit()];
                byteBufferSerializeTreeToByteBuffer2.get(bArr2);
                strName = Base64.encodeToString(bArr2, 2);
            } else if (C4L4.class.isAssignableFrom(cls)) {
                ((C4L4) obj).Cvg(c4mk, abstractC90784Lo);
                return;
            } else {
                if (!cls.isEnum()) {
                    if (Collection.class.isAssignableFrom(cls)) {
                        A08(c4mk, abstractC90784Lo, (Collection) obj);
                        return;
                    } else {
                        c4mk.A0X(obj);
                        return;
                    }
                }
                strName = ((Enum) obj).name();
            }
            c4mk.A1A(strName);
        }
    }

    public static void A06(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj, String str) {
        if (obj != null) {
            c4mk.A16(str);
            A05(c4mk, abstractC90784Lo, obj);
        }
    }

    public static void A07(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, String str, Collection collection) {
        if (collection != null) {
            c4mk.A16(str);
            A08(c4mk, abstractC90784Lo, collection);
        }
    }

    public static void A08(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Collection collection) {
        if (collection != null) {
            c4mk.A0l();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                A05(c4mk, abstractC90784Lo, it.next());
            }
            c4mk.A0i();
        }
    }

    public static void A09(C4MK c4mk, Boolean bool, String str) {
        if (bool != null) {
            c4mk.A16(str);
            c4mk.A1D(bool.booleanValue());
        }
    }

    public static void A0A(C4MK c4mk, Double d, String str) {
        if (d != null) {
            c4mk.A16(str);
            c4mk.A0o(d.doubleValue());
        }
    }

    public static void A0B(C4MK c4mk, Float f, String str) {
        if (f != null) {
            c4mk.A16(str);
            c4mk.A0p(f.floatValue());
        }
    }

    public static void A0C(C4MK c4mk, Integer num, String str) {
        if (num != null) {
            c4mk.A16(str);
            c4mk.A0q(num.intValue());
        }
    }

    public static void A0D(C4MK c4mk, Long l, String str) {
        if (l != null) {
            c4mk.A16(str);
            c4mk.A0u(l.longValue());
        }
    }

    public static void A0E(C4MK c4mk, String str, String str2) {
        if (str2 != null) {
            c4mk.A16(str);
            c4mk.A1A(str2);
        }
    }
}
