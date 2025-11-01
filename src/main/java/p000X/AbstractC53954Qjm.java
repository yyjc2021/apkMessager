package p000X;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qjm */
/* loaded from: classes10.dex */
public abstract class AbstractC53954Qjm {
    public static C52743Psd A00(Class clazz, String fieldName) {
        try {
            Field declaredField = clazz.getDeclaredField(fieldName);
            C52743Psd c52743Psd = new C52743Psd();
            c52743Psd.A00 = declaredField;
            declaredField.setAccessible(true);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c52743Psd;
        } catch (NoSuchFieldException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    public static void A01(C4G6 multimap, ObjectInputStream stream, int distinctKeys) {
        for (int i = 0; i < distinctKeys; i++) {
            Collection collectionAWR = multimap.AWR(stream.readObject());
            int i2 = stream.readInt();
            for (int i3 = 0; i3 < i2; i3++) {
                collectionAWR.add(stream.readObject());
            }
        }
    }

    public static void A02(C4G6 multimap, ObjectOutputStream stream) {
        stream.writeInt(multimap.AA8().size());
        Iterator itA12 = AnonymousClass001.A12(multimap.AA8());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            stream.writeObject(entryA13.getKey());
            stream.writeInt(((Collection) entryA13.getValue()).size());
            Iterator it = ((Collection) entryA13.getValue()).iterator();
            while (it.hasNext()) {
                stream.writeObject(it.next());
            }
        }
    }

    public static void A03(InterfaceC83833ut multiset, ObjectOutputStream stream) {
        stream.writeInt(multiset.entrySet().size());
        for (QRh qRh : multiset.entrySet()) {
            stream.writeObject(qRh.A01());
            stream.writeInt(qRh.A00());
        }
    }
}
