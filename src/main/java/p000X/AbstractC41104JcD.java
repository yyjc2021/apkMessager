package p000X;

import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import com.facebook.nativetemplates.binary.NativeTemplatesJSONProcessor;
import com.facebook.orca.R;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.JcD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41104JcD {
    public static int A00(C41623Jke c41623Jke) {
        int i = c41623Jke.A00;
        if (i != 0) {
            return i;
        }
        int iNextInt = C41623Jke.A06.nextInt();
        c41623Jke.A00 = iNextInt;
        return iNextInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JU1 A01(C41623Jke c41623Jke, C41676Jlb c41676Jlb, ImmutableList immutableList, C118825ig c118825ig) {
        JU1 ju1A00;
        I8C i8cAsb;
        String strA0n;
        C42618KEn c42618KEn;
        String str = c41623Jke.A03;
        LruCache lruCache = AbstractC40558JIz.A00;
        if (str != null) {
            LruCache lruCache2 = AbstractC40558JIz.A00;
            JU1 ju1 = (JU1) lruCache.get(str);
            if (ju1 != null) {
                lruCache2.remove(str);
                return ju1;
            }
        }
        C36599HaA c36599HaAA04 = AbstractC42032JuC.A04(c118825ig);
        C42620KEp c42620KEp = new C42620KEp();
        c42620KEp.A06 = C18N.A11();
        c42620KEp.A05 = C18N.A11();
        c42620KEp.A04 = c118825ig;
        c42620KEp.A01 = c41676Jlb;
        c42620KEp.A02 = c36599HaAA04;
        c42620KEp.A03 = null;
        c42620KEp.A00 = c41623Jke;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC42032JuC.A06(c118825ig).ABK("parseNTGraphQLObjectToTemplate");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC42032JuC.A06(c118825ig).ASO(100, A00(c41623Jke));
        L00 l00A06 = AbstractC42032JuC.A06(c118825ig);
        int iA00 = A00(c41623Jke);
        String str2 = c41623Jke.A02;
        if (str2 == null) {
            str2 = StrictModeDI.empty;
        }
        l00A06.ASI(100, iA00, "logging_id", str2);
        try {
            try {
                AbstractC42032JuC.A06(c118825ig).ASI(100, A00(c41623Jke), "bundle_count", String.valueOf(immutableList.size()));
                AbstractC42032JuC.A01(c118825ig);
                int length = 0;
                for (int i = 0; i < immutableList.size(); i++) {
                    L0X l0x = (L0X) immutableList.get(i);
                    String strA0t = ((HT4) l0x).A0t(-318902206);
                    if (strA0t != null) {
                        length += strA0t.length();
                    }
                    C118825ig c118825ig2 = c42620KEp.A04;
                    C41623Jke c41623Jke2 = c42620KEp.A00;
                    int iHashCode = l0x.hashCode();
                    try {
                        AbstractC41934Js0.A03(c118825ig2, "parse");
                        HT4 ht4 = (HT4) l0x;
                        String strA0t2 = ht4.A0t(-318902206);
                        if (strA0t2 != null) {
                            AbstractC42032JuC.A06(c118825ig2).ASO(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, iHashCode);
                            L00 l00A062 = AbstractC42032JuC.A06(c118825ig2);
                            String str3 = c41623Jke2.A02;
                            if (str3 == null) {
                                str3 = StrictModeDI.empty;
                            }
                            l00A062.ASI(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, iHashCode, "logging_id", str3);
                            Map map = c41623Jke2.A04;
                            C36599HaA c36599HaA = c42620KEp.A02;
                            String strA0t3 = ht4.A0t(-1296901011);
                            String strA0t4 = ht4.A0t(-479722257);
                            String strA0t5 = ht4.A0t(-1776276536);
                            ImmutableList immutableListA0Z = ht4.A0Z(1942176868);
                            if (strA0t3 != null) {
                                Iterator itA12 = AnonymousClass001.A12(C42033JuD.A04(strA0t3));
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    String strA0j = AnonymousClass001.A0j(entryA13);
                                    String str4 = c36599HaA.A00;
                                    if (str4 != null) {
                                        strA0j = AbstractC10760Rg.A0Z(str4, strA0j);
                                    }
                                    entryA13.getValue();
                                    if (C36599HaA.A00(AbstractC36939Hfp.A00(c118825ig2), c36599HaA, c118825ig2, strA0j, 0, false) != null) {
                                        AbstractC40438JEh.A00(c118825ig2, entryA13.getValue(), strA0j, Collections.emptyList());
                                    } else {
                                        c36599HaA.A02.put(strA0j, new C42618KEn(entryA13.getValue()));
                                        AbstractC36436HSr.A1T(c118825ig2);
                                        AbstractC42032JuC.A01(c118825ig2);
                                    }
                                }
                            }
                            C38916IcM c38916IcMA00 = AbstractC42032JuC.A00(c118825ig2, "NTState");
                            if (c38916IcMA00 != null) {
                                if (strA0t4 != null) {
                                    AbstractC93744aC.A17(c118825ig2.A00);
                                    Iterator itA122 = AnonymousClass001.A12(C42033JuD.A04(strA0t4));
                                    while (itA122.hasNext()) {
                                        Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                                        entryA132.getKey();
                                        entryA132.getValue();
                                        Map map2 = c36599HaA.A02;
                                        if (!map2.containsKey(entryA132.getKey())) {
                                            Object key = entryA132.getKey();
                                            String strA0j2 = AnonymousClass001.A0j(entryA132);
                                            Object value = entryA132.getValue();
                                            int i2 = c38916IcMA00.A00 + 1;
                                            c38916IcMA00.A00 = i2;
                                            if (i2 >= 100) {
                                                c38916IcMA00.A00 = 0;
                                                HashMap map3 = c38916IcMA00.A02;
                                                Iterator itA10 = AnonymousClass001.A10(map3);
                                                while (itA10.hasNext()) {
                                                    Map.Entry entryA133 = AnonymousClass001.A13(itA10);
                                                    if (((Reference) entryA133.getValue()).get() == null) {
                                                        map3.remove(entryA133.getKey());
                                                    }
                                                }
                                            }
                                            HashMap map4 = c38916IcMA00.A02;
                                            Reference reference = (Reference) map4.get(strA0j2);
                                            if (reference == null || (c42618KEn = (C42618KEn) reference.get()) == null) {
                                                c42618KEn = new C42618KEn(value);
                                                map4.put(strA0j2, AbstractC93734aB.A1C(c42618KEn));
                                            }
                                            map2.put(key, c42618KEn);
                                        }
                                    }
                                }
                                if (strA0t5 != null && map != null) {
                                    AbstractC36939Hfp.A00(c118825ig2);
                                    Iterator itA123 = AnonymousClass001.A12(C42033JuD.A04(strA0t5));
                                    while (itA123.hasNext()) {
                                        Map.Entry entryA134 = AnonymousClass001.A13(itA123);
                                        entryA134.getKey();
                                        entryA134.getValue();
                                        C42618KEn c42618KEn2 = (C42618KEn) map.get(entryA134.getKey());
                                        entryA134.getValue();
                                        C42033JuD.A06(c42618KEn2, "A null state scoped was passed in to CDS, please insert a state scope at %s");
                                        String strA0i = AnonymousClass001.A0i(entryA134);
                                        if (!(!AnonymousClass001.A1U(c118825ig2.A00(R.id._name_removed__res_0x7f0b0f9c)))) {
                                            if (C36599HaA.A00(AbstractC36939Hfp.A00(c118825ig2), c36599HaA, c118825ig2, strA0i, 0, false) != null) {
                                                AbstractC40438JEh.A00(c118825ig2, c42618KEn2.Asd(AbstractC42032JuC.A01(c118825ig2)), strA0i, Collections.emptyList());
                                            }
                                            c36599HaA.A02.put(strA0i, c42618KEn2);
                                        } else if (c36599HaA.A02.containsKey(strA0i)) {
                                            AbstractC40438JEh.A00(c118825ig2, c42618KEn2.Asd(AbstractC42032JuC.A01(c118825ig2)), strA0i, Collections.emptyList());
                                        } else {
                                            c36599HaA.A02.put(strA0i, c42618KEn2);
                                        }
                                        AbstractC93754aD.A1Q(entryA134, c36599HaA.A01);
                                    }
                                }
                                if (!(!AnonymousClass001.A1U(c118825ig2.A00(R.id._name_removed__res_0x7f0b0f9c)))) {
                                    AbstractC36939Hfp.A00(c118825ig2);
                                    Iterator<E> it = immutableListA0Z.iterator();
                                    while (it.hasNext()) {
                                        String strA0h = AnonymousClass001.A0h(it);
                                        LinkedList linkedList = ((AbstractC36708Hbw) c38916IcMA00).A01;
                                        synchronized (linkedList) {
                                            try {
                                                Iterator it2 = linkedList.iterator();
                                                while (it2.hasNext()) {
                                                    C118825ig c118825ig3 = (C118825ig) ((WeakReference) it2.next()).get();
                                                    if (c118825ig3 == null) {
                                                        it2.remove();
                                                    } else {
                                                        Object obj = AbstractC42032JuC.A04(c118825ig3).A02.get(strA0h);
                                                        if (obj != null) {
                                                            c36599HaA.A02.put(strA0h, obj);
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                        String strA09 = AbstractC42032JuC.A09(c118825ig2);
                                        if (strA09 == null) {
                                            strA09 = StrictModeDI.empty;
                                        }
                                        String strA0x = AbstractC10760Rg.A0x("Can't find existing referenced state ", strA0h, " for context ", strA09);
                                        Handler handler = C42033JuD.A00;
                                        C0CO.A06(false, strA0x);
                                        throw C0RU.createAndThrow();
                                    }
                                }
                            }
                            L00 l00A063 = AbstractC42032JuC.A06(c118825ig2);
                            int length2 = strA0t2.length();
                            l00A063.ASI(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, iHashCode, "PARSE_SIZE", String.valueOf(length2));
                            AbstractC42032JuC.A06(c118825ig2).ASN(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, iHashCode, "BUNDLE_ATTRIBUTE_MAP_START");
                            ImmutableList immutableListB2b = l0x.B2b();
                            C43282KcC c43282KcC = new C43282KcC(immutableListB2b.size());
                            HashSet hashSetA0x = null;
                            Set setA1B = c41623Jke2.A05;
                            C4GG it3 = immutableListB2b.iterator();
                            while (it3.hasNext()) {
                                L0W l0w = (L0W) it3.next();
                                HT4 ht42 = (HT4) l0w;
                                String strA0l = ht42.A0l();
                                if (strA0l == null) {
                                    C18960nH.A03(C41935Js1.class, "Null name");
                                } else {
                                    c43282KcC.put(l0w, strA0l);
                                    if (setA1B != null && (i8cAsb = l0w.Asb()) != null && (strA0n = i8cAsb.A0n()) != null) {
                                        setA1B.add(strA0n);
                                    }
                                    String strA0n2 = ht42.A0n();
                                    if (strA0n2 != null) {
                                        if (hashSetA0x == null) {
                                            hashSetA0x = AnonymousClass001.A0x();
                                        }
                                        hashSetA0x.add(strA0n2);
                                    }
                                }
                            }
                            if (hashSetA0x != null) {
                                if (setA1B == null) {
                                    setA1B = AbstractC165607oQ.A1B();
                                    c41623Jke2.A05 = setA1B;
                                }
                                setA1B.addAll(hashSetA0x);
                            }
                            AbstractC42032JuC.A06(c118825ig2).ASN(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, iHashCode, "BUNDLE_ATTRIBUTE_MAP_END");
                            C42619KEo c42619KEo = new C42619KEo();
                            c42619KEo.A00 = c43282KcC;
                            c42620KEp.A03 = c42619KEo;
                            C118825ig c118825ig4 = c42620KEp.A04;
                            AbstractC42032JuC.A06(c118825ig4).ASN(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, iHashCode, "start_onboard_binary_compilation");
                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length2 * 2);
                            C24750yX.A0C(byteBufferAllocateDirect);
                            AbstractC42032JuC.A06(c118825ig4).ASN(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, iHashCode, "binary_buffer_allocate");
                            long j = iHashCode;
                            synchronized (NativeTemplatesJSONProcessor.INSTANCE) {
                                try {
                                    if (!NativeTemplatesJSONProcessor.isSoLibraryLoaded) {
                                        C20050pB.loadLibrary("ntbinary-util");
                                        NativeTemplatesJSONProcessor.isSoLibraryLoaded = true;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            boolean zIsDirect = byteBufferAllocateDirect.isDirect();
                            Handler handler2 = C42033JuD.A00;
                            C0CO.A06(zIsDirect, "Requires direct byte buffer.");
                            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                            if (NativeTemplatesJSONProcessor.nativeGetBinaryForJSON(strA0t2, byteBufferAllocateDirect, j) < 0) {
                                throw AnonymousClass001.A0P("Bytecode failed to compile (-1)");
                            }
                            AbstractC42032JuC.A06(c118825ig4).ASN(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, iHashCode, "binary_buffer_compiled");
                            L02 l02 = (L02) AbstractC40437JEg.A00(c42620KEp, null, c42620KEp.A00.A01, byteBufferAllocateDirect, Integer.MAX_VALUE);
                            AbstractC42032JuC.A06(c118825ig2).ASJ(iHashCode, C18O.A1W(Looper.getMainLooper(), Looper.myLooper()));
                            AbstractC42032JuC.A06(c118825ig2).ASM(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, iHashCode);
                            if (l02 != null) {
                                arrayListA0t.add(l02);
                            }
                        } else {
                            continue;
                        }
                    } catch (Exception e) {
                        AbstractC42032JuC.A06(c118825ig2).ASL(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, iHashCode);
                        String str5 = c41623Jke2.A02;
                        if (str5 == null) {
                            str5 = StrictModeDI.empty;
                        }
                        AbstractC41934Js0.A00(c118825ig2, new IllegalArgumentException(AbstractC10760Rg.A0Z("Error parsing bundle: ", str5), e));
                    }
                }
                AbstractC42032JuC.A06(c118825ig).ASI(100, A00(c41623Jke), AnonymousClass000.A00(77), String.valueOf(length));
                AbstractC42032JuC.A06(c118825ig).ASM(100, A00(c41623Jke));
                ju1A00 = c42620KEp.A00(arrayListA0t);
            } catch (Exception e2) {
                AbstractC42032JuC.A06(c118825ig).ASL(100, A00(c41623Jke));
                AbstractC41934Js0.A00(c118825ig, e2);
                arrayListA0t.clear();
                ju1A00 = c42620KEp.A00(arrayListA0t);
            }
            return ju1A00;
        } finally {
            L00.A00(c118825ig);
        }
    }
}
