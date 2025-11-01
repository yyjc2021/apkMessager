package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphql.modelutil.parcel.ModelParcelHelper$LazyHolder;
import com.facebook.graphql.modelutil.parcel.TreeParcelable;
import com.facebook.graphservice.interfaces.Tree;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NQ3 {
    /* JADX WARN: Multi-variable type inference failed */
    public static Parcelable A00(Object obj) {
        ModelParcelHelper$LazyHolder modelParcelHelper$LazyHolder;
        if (obj instanceof Tree) {
            Tree treeA0I = (Tree) obj;
            if (!treeA0I.isValidGraphServicesJNIModel()) {
                treeA0I = ((BaseModelWithTree) obj).A0I();
                Preconditions.checkNotNull(treeA0I);
            }
            String strA0Y = AnonymousClass001.A0Y(treeA0I);
            int typeTag = treeA0I.getTypeTag();
            byte[] bArrA01 = TreeParcelable.A01(treeA0I);
            TreeParcelable treeParcelable = new TreeParcelable();
            treeParcelable.A02 = strA0Y;
            treeParcelable.A00 = typeTag;
            treeParcelable.A03 = bArrA01;
            treeParcelable.A01 = treeA0I;
            modelParcelHelper$LazyHolder = treeParcelable;
        } else {
            C18960nH.A0G("ModelParcelHelper", "Non-Tree type model conversion to Parcelable");
            ModelParcelHelper$LazyHolder modelParcelHelper$LazyHolder2 = new ModelParcelHelper$LazyHolder();
            if (!(obj instanceof Parcelable)) {
                throw AnonymousClass001.A0L("Object param must implement a serialization format");
            }
            modelParcelHelper$LazyHolder2.A01 = (Parcelable) obj;
            modelParcelHelper$LazyHolder2.A00 = 2;
            modelParcelHelper$LazyHolder = modelParcelHelper$LazyHolder2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return modelParcelHelper$LazyHolder;
    }

    public static Tree A01(Parcel parcel) {
        int i = parcel.readInt();
        if (i == 1) {
            try {
                TreeParcelable treeParcelableA00 = TreeParcelable.A00(parcel);
                if (treeParcelableA00 != null) {
                    return treeParcelableA00.A02();
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("Invalid parcel passed", e);
            }
        } else if (i != -1) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0V("Invalid mode integer at beginning of parcel: ", i));
        }
        return null;
    }

    @NeverInline
    public static Object A02(Bundle bundle, String str) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable(str)) == null) {
            return null;
        }
        return A03(parcelable);
    }

    public static Object A03(Parcelable parcelable) {
        if (parcelable instanceof TreeParcelable) {
            try {
                return ((TreeParcelable) parcelable).A02();
            } catch (Exception e) {
                throw AbstractC10760Rg.A04("Exception deserializing GraphQL model from Parcel: ", e.getMessage());
            }
        }
        if (!(parcelable instanceof ModelParcelHelper$LazyHolder)) {
            throw AnonymousClass001.A0P("Unknown GraphQL model type in Parcel");
        }
        C18960nH.A0G("ModelParcelHelper", "Parcelable deprecated flatbuffer model");
        Parcelable parcelable2 = ((ModelParcelHelper$LazyHolder) parcelable).A01;
        if (parcelable2 != null) {
            Class<?> cls = parcelable2.getClass();
            if (!Object.class.isAssignableFrom(cls)) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Type mismatch. Expected ", Object.class.getName(), ", got ", cls.getName()));
            }
        }
        return parcelable2;
    }

    public static ArrayList A04(Bundle bundle, String str) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(str);
        if (parcelableArrayList == null) {
            return null;
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(parcelableArrayList.size());
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            Parcelable parcelable = (Parcelable) it.next();
            if (parcelable != null) {
                arrayListA0u.add(A03(parcelable));
            } else {
                arrayListA0u.add(null);
            }
        }
        return arrayListA0u;
    }

    public static ArrayList A05(Parcel parcel) {
        int i = parcel.readInt();
        if (i == -1) {
            return null;
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayListA0u.add(A01(parcel));
        }
        return arrayListA0u;
    }

    public static void A06(Intent intent, InterfaceC39441nf interfaceC39441nf, String str) {
        intent.putExtra(str, interfaceC39441nf == null ? null : A00(interfaceC39441nf));
    }

    @NeverInline
    public static void A07(Bundle bundle, InterfaceC39441nf interfaceC39441nf, String str) {
        bundle.putParcelable(str, interfaceC39441nf == null ? null : A00(interfaceC39441nf));
    }

    public static void A08(Bundle bundle, String str, List list) {
        ArrayList<? extends Parcelable> arrayList = null;
        if (list != null) {
            ArrayList<? extends Parcelable> arrayListA0r = C18O.A0r(list);
            for (Object obj : list) {
                if (obj != null) {
                    arrayListA0r.add(A00(obj));
                } else {
                    arrayListA0r.add(null);
                }
            }
            arrayList = arrayListA0r;
        }
        bundle.putParcelableArrayList(str, arrayList);
    }

    public static void A09(Parcel parcel, InterfaceC39441nf interfaceC39441nf) {
        if (!(interfaceC39441nf instanceof Tree)) {
            if (interfaceC39441nf != null) {
                throw AnonymousClass001.A0L("Unknown GraphQLModel concrete type!");
            }
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(1);
        Tree treeA0I = (Tree) interfaceC39441nf;
        if (!treeA0I.isValidGraphServicesJNIModel()) {
            treeA0I = ((BaseModelWithTree) interfaceC39441nf).A0I();
        }
        if (treeA0I != null) {
            String strA0Y = AnonymousClass001.A0Y(treeA0I);
            int typeTag = treeA0I.getTypeTag();
            byte[] bArrA01 = TreeParcelable.A01(treeA0I);
            parcel.writeString("default");
            parcel.writeString(strA0Y);
            parcel.writeInt(typeTag);
            parcel.writeInt(bArrA01.length);
            parcel.writeByteArray(bArrA01);
        }
    }

    public static void A0A(Parcel parcel, List list) {
        parcel.writeInt(list == null ? -1 : list.size());
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                A09(parcel, (InterfaceC39441nf) it.next());
            }
        }
    }
}
