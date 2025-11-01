package p000X;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers$NonSerializableMemoizingSupplier;
import com.google.common.collect.CompactHashMap;
import com.google.common.collect.EmptyImmutableSetMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.RegularImmutableSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mud */
/* loaded from: classes9.dex */
public final class C48144Mud {
    public final C60002nv A00;
    public final Supplier A01;
    public final ContentResolver A02;
    public final C46838MSd A03;
    public final C60342oW A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C48144Mud(ContentResolver contentResolver, final Context context, final MP9 mp9, C60342oW c60342oW, final C60002nv c60002nv) {
        ImmutableSetMultimap immutableSetMultimap;
        this.A04 = c60342oW;
        this.A02 = contentResolver;
        this.A00 = c60002nv;
        final PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            throw AnonymousClass001.A0P("PackageManager is null");
        }
        Signature signature = AbstractC60082o3.A00;
        L76.A01("com.facebook.appmanager", signature);
        CompactHashMap compactHashMap = new CompactHashMap();
        C1C4 c1c4A01 = (C1C4) compactHashMap.get("com.facebook.appmanager");
        if (c1c4A01 == null) {
            c1c4A01 = ImmutableSet.A01(4);
            compactHashMap.put("com.facebook.appmanager", c1c4A01);
        }
        c1c4A01.add(signature);
        Signature signature2 = AbstractC60082o3.A01;
        L76.A01("com.facebook.appmanager", signature2);
        C1C4 c1c4A012 = (C1C4) compactHashMap.get("com.facebook.appmanager");
        if (c1c4A012 == null) {
            c1c4A012 = ImmutableSet.A01(4);
            compactHashMap.put("com.facebook.appmanager", c1c4A012);
        }
        c1c4A012.add(signature2);
        Signature signature3 = AbstractC60082o3.A02;
        L76.A01("com.facebook.appmanager", signature3);
        C1C4 c1c4A013 = (C1C4) compactHashMap.get("com.facebook.appmanager");
        if (c1c4A013 == null) {
            c1c4A013 = ImmutableSet.A01(4);
            compactHashMap.put("com.facebook.appmanager", c1c4A013);
        }
        c1c4A013.add(signature3);
        Set<Map.Entry<K, V>> setEntrySet = compactHashMap.entrySet();
        if (setEntrySet.isEmpty()) {
            immutableSetMultimap = EmptyImmutableSetMultimap.A00;
        } else {
            ImmutableMap.Builder builder = new ImmutableMap.Builder(setEntrySet.size());
            Iterator it = setEntrySet.iterator();
            int size = 0;
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                Object key = entryA13.getKey();
                ImmutableSet immutableSetA08 = ImmutableSet.A08(((C1F6) entryA13.getValue()).build());
                if (!immutableSetA08.isEmpty()) {
                    builder.put(key, immutableSetA08);
                    size += immutableSetA08.size();
                }
            }
            immutableSetMultimap = new ImmutableSetMultimap(builder.buildOrThrow(), size);
            immutableSetMultimap.A00 = RegularImmutableSet.A05;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C46838MSd c46838MSd = new C46838MSd();
        c46838MSd.A00 = packageManager;
        c46838MSd.A01 = ImmutableSet.A08(regularImmutableSet);
        Preconditions.checkNotNull(immutableSetMultimap);
        if (immutableSetMultimap.isEmpty()) {
            immutableSetMultimap = EmptyImmutableSetMultimap.A00;
        } else if (((ImmutableMultimap) immutableSetMultimap).A01.isPartialView()) {
            Set setEntrySet2 = immutableSetMultimap.AA8().entrySet();
            if (!setEntrySet2.isEmpty()) {
                ImmutableMap.Builder builder2 = new ImmutableMap.Builder(setEntrySet2.size());
                Iterator it2 = setEntrySet2.iterator();
                int size2 = 0;
                while (it2.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(it2);
                    Object key2 = entryA132.getKey();
                    ImmutableSet immutableSetA082 = ImmutableSet.A08((Collection) entryA132.getValue());
                    if (!immutableSetA082.isEmpty()) {
                        builder2.put(key2, immutableSetA082);
                        size2 += immutableSetA082.size();
                    }
                }
                immutableSetMultimap = new ImmutableSetMultimap(builder2.buildOrThrow(), size2);
                immutableSetMultimap.A00 = regularImmutableSet;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        c46838MSd.A02 = immutableSetMultimap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c46838MSd;
        this.A01 = new Suppliers$NonSerializableMemoizingSupplier(new Supplier() { // from class: X.O4N
            /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x009d  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00ba  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00bc  */
            @Override // com.google.common.base.Supplier
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() throws PackageManager.NameNotFoundException {
                Integer num;
                MR3 mr3;
                boolean z;
                int i;
                Integer num2;
                ProviderInfo providerInfoResolveContentProvider;
                Integer num3;
                IllegalArgumentException illegalArgumentExceptionA03;
                Context context2 = context;
                PackageManager packageManager2 = packageManager;
                C60002nv c60002nv2 = c60002nv;
                MP9 mp92 = mp9;
                MY1 my1 = new MY1();
                C60152oA c60152oAA00 = c60002nv2.A00();
                C60112o6 c60112o6A00 = c60002nv2.A00.A00();
                C60142o9 c60142o9A00 = c60002nv2.A01.A00();
                try {
                    providerInfoResolveContentProvider = packageManager2.resolveContentProvider(AbstractC47587Mkr.A01, 0);
                } catch (Exception e) {
                    e = e;
                    num = C0RG.A00;
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        int componentEnabledSetting = packageManager2.getComponentEnabledSetting(new ComponentName(((PackageItemInfo) providerInfoResolveContentProvider).packageName, ((PackageItemInfo) providerInfoResolveContentProvider).name));
                        if (componentEnabledSetting != 0) {
                            if (componentEnabledSetting == 1) {
                                num3 = C0RG.A0u;
                            } else if (componentEnabledSetting != 2) {
                                num3 = C0RG.A0j;
                                illegalArgumentExceptionA03 = AbstractC10760Rg.A03("Unexpected component setting: ", componentEnabledSetting);
                                mr3 = new MR3();
                                mr3.A00 = num3;
                                mr3.A01 = illegalArgumentExceptionA03;
                            } else {
                                num3 = C0RG.A0Y;
                            }
                        } else if (!providerInfoResolveContentProvider.isEnabled()) {
                            num3 = C0RG.A0N;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        num = C0RG.A0C;
                        mr3 = new MR3();
                        mr3.A00 = num;
                        mr3.A01 = e;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        my1.A00 = mr3;
                        my1.A04 = c60152oAA00.A06;
                        my1.A05 = c60152oAA00.A05;
                        if (c60142o9A00 == null) {
                        }
                        my1.A01 = z;
                        my1.A03 = C50c.A00(context2).A01;
                        if (mp92 == null) {
                        }
                        my1.A02 = c60112o6A00 != null && c60112o6A00.A07 && c60112o6A00.A01 >= i;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return my1;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    my1.A00 = mr3;
                    my1.A04 = c60152oAA00.A06;
                    my1.A05 = c60152oAA00.A05;
                    if (c60142o9A00 == null || !c60142o9A00.A05) {
                        z = false;
                    } else {
                        z = true;
                        if (!c60142o9A00.A04.contains(EnumC60132o8.INSTALL)) {
                        }
                    }
                    my1.A01 = z;
                    my1.A03 = C50c.A00(context2).A01;
                    if (mp92 == null || (num2 = mp92.A00) == null) {
                        i = 22;
                    } else {
                        int iIntValue = num2.intValue();
                        i = 9;
                        if (iIntValue >= 9) {
                            i = iIntValue;
                        }
                    }
                    my1.A02 = c60112o6A00 != null && c60112o6A00.A07 && c60112o6A00.A01 >= i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return my1;
                }
                num3 = C0RG.A01;
                illegalArgumentExceptionA03 = null;
                mr3 = new MR3();
                mr3.A00 = num3;
                mr3.A01 = illegalArgumentExceptionA03;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                my1.A00 = mr3;
                my1.A04 = c60152oAA00.A06;
                my1.A05 = c60152oAA00.A05;
                if (c60142o9A00 == null) {
                    z = false;
                }
                my1.A01 = z;
                my1.A03 = C50c.A00(context2).A01;
                if (mp92 == null) {
                    i = 22;
                }
                my1.A02 = c60112o6A00 != null && c60112o6A00.A07 && c60112o6A00.A01 >= i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return my1;
            }
        });
    }
}
