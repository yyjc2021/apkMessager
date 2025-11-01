package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;
import com.facebook.common.irpgo.IRPGO;
import com.facebook.common.util.TriState;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.InflaterInputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.51L */
/* loaded from: classes4.dex */
public final class C51L implements InterfaceC162087iA, CallerContextable {
    public static final String __redex_internal_original_name = "DeadCodeUploadConditionalWorker";
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public static void A00(C16510iU c16510iU, C51L c51l, C43O c43o, String str) {
        InterfaceC93664a3 interfaceC93664a3 = (InterfaceC93664a3) c51l.A00.get();
        MQL mql = new MQL();
        mql.A01 = str;
        mql.A00 = c16510iU;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c43o.A02(new C43S(TriState.UNSET, interfaceC93664a3, mql, null, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0137  */
    @Override // p000X.InterfaceC162087iA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean CtB(C51K c51k) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Class<C51L> cls;
        boolean z;
        File fileA00;
        C16510iU c16510iU;
        List listA0t;
        DataInputStream dataInputStream;
        int i;
        C43N c43n = (C43N) C272118f.A01(65732);
        Context context = (Context) AbstractC272018e.A09(this.A02, 66026);
        C43O c43o = new C43O(c43n);
        long[] jArrA03 = ClassTracingLogger.A03();
        HashMap mapA00 = ClassTracingLogger.A00();
        C16510iU c16510iU2 = new C16510iU();
        c16510iU2.A01 = jArrA03;
        c16510iU2.A00 = mapA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = C17890lF.A00().A00;
        if (c16510iU2.A01.length > 0) {
            A00(c16510iU2, this, c43o, str);
            cls = C51L.class;
            z = true;
        } else {
            cls = C51L.class;
            C18960nH.A03(cls, "No class loads in main process, collection must not be active");
            z = false;
        }
        if (C0OK.A01(context) && (fileA00 = C0OK.A00(context)) != null) {
            File[] fileArrListFiles = fileA00.listFiles();
            if (fileArrListFiles == null || (fileArrListFiles.length) == 0) {
                fileA00.getAbsolutePath();
            } else {
                HashMap mapA0w = AnonymousClass001.A0w();
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    String[] strArrSplit = name.split("_");
                    if (strArrSplit.length == 2) {
                        String str2 = strArrSplit[0];
                        if (str2 != null) {
                            try {
                                dataInputStream = new DataInputStream(new InflaterInputStream(new FileInputStream(file)));
                                try {
                                    i = dataInputStream.readInt();
                                } catch (Throwable th) {
                                    try {
                                        dataInputStream.close();
                                    } catch (Throwable th2) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException e) {
                                try {
                                    C18960nH.A08(C0OK.class, "Couldn't read trace from '%s'", e, file.getCanonicalPath());
                                } catch (IOException e2) {
                                    C18960nH.A08(C0OK.class, "Couldn't read trace or file path", e2, new Object[0]);
                                }
                            }
                            if (i > 65535) {
                                C18960nH.A02(C0OK.class, "Trace contains too many thread mappings, probably corrupt, skipping");
                            } else {
                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                for (int i2 = 0; i2 < i; i2++) {
                                    mapA0w2.put(Long.valueOf(dataInputStream.readLong()), dataInputStream.readUTF());
                                }
                                int i3 = dataInputStream.readInt();
                                if (i3 > 100000) {
                                    C18960nH.A02(C0OK.class, "Trace is too large, probably corrupt, skipping");
                                } else {
                                    long[] jArr = new long[i3];
                                    for (int i4 = 0; i4 < i3; i4++) {
                                        jArr[i4] = dataInputStream.readLong();
                                    }
                                    if (!file.delete()) {
                                        C18960nH.A0B(C0OK.class, "Couldn't delete '%s'", file.getCanonicalPath());
                                    }
                                    c16510iU = new C16510iU();
                                    c16510iU.A01 = jArr;
                                    c16510iU.A00 = mapA0w2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    dataInputStream.close();
                                    listA0t = (List) mapA0w.get(str2);
                                    if (listA0t == null) {
                                        listA0t = AnonymousClass001.A0t();
                                        mapA0w.put(str2, listA0t);
                                    }
                                    listA0t.add(c16510iU);
                                }
                            }
                            file.delete();
                            dataInputStream.close();
                            c16510iU = null;
                            listA0t = (List) mapA0w.get(str2);
                            if (listA0t == null) {
                            }
                            listA0t.add(c16510iU);
                        } else {
                            continue;
                        }
                    } else {
                        C18960nH.A0C(C0OK.class, "Unexpected file: %s", name);
                    }
                }
                if (mapA0w.size() > 0) {
                    Iterator itA10 = AnonymousClass001.A10(mapA0w);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        for (C16510iU c16510iU3 : (List) entryA13.getValue()) {
                            if (c16510iU3.A01.length > 0) {
                                A00(c16510iU3, this, c43o, strA0j);
                                z = true;
                            }
                        }
                    }
                }
            }
        }
        long[] executedFunctionIds = IRPGO.INSTANCE.getExecutedFunctionIds();
        if (executedFunctionIds.length > 0) {
            InterfaceC93664a3 interfaceC93664a3 = (InterfaceC93664a3) this.A01.get();
            C16510iU c16510iU4 = new C16510iU();
            c16510iU4.A01 = executedFunctionIds;
            c16510iU4.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MQL mql = new MQL();
            mql.A01 = str;
            mql.A00 = c16510iU4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c43o.A02(new C43S(TriState.UNSET, interfaceC93664a3, mql, null, null));
        } else {
            C18960nH.A03(cls, "No function calls loads in main process, collection must not be active");
            if (!z) {
                return true;
            }
        }
        try {
            c43o.A01(CallerContext.A06(cls), "dead_code_class_traces");
            return true;
        } catch (Exception e3) {
            C18960nH.A08(cls, "Failed to upload class and function usage info", e3, new Object[0]);
            return false;
        }
    }
}
