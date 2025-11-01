package p000X;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32421Zv {
    public final File A00;

    public C32421Zv(Context context) {
        File dir = context.getDir("light_prefs", 0);
        this.A00 = dir == null ? AnonymousClass001.A0F(C28891Gs.A00(context), "app_light_prefs") : dir;
    }

    public final HashMap A00(String str, boolean z) {
        C32471a2 c32471a2;
        C24750yX.A0G(str, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        File[] fileArrListFiles = this.A00.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                arrayListA0t.add(file);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            File[] fileArrListFiles2 = ((File) it.next()).listFiles();
            C24750yX.A0C(fileArrListFiles2);
            AbstractC11850Vz.A05(fileArrListFiles2.length == 0 ? C17700kr.A00 : new C16X(fileArrListFiles2), arrayListA0t2);
        }
        ArrayList<File> arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj : arrayListA0t2) {
            if (((File) obj).isFile()) {
                arrayListA0t3.add(obj);
            }
        }
        for (File file2 : arrayListA0t3) {
            String name = file2.getName();
            if (z) {
                C24750yX.A0C(name);
                if (C24750yX.A0W("lsp", 1, name)) {
                    String name2 = file2.getName();
                    C24750yX.A0C(name2);
                    List listA0N = AbstractC18130li.A0N(name2, new String[]{"."}, 4);
                    if (listA0N.size() == 4 && C24750yX.areEqual(listA0N.get(0), "lsp") && C24750yX.areEqual(listA0N.get(3), str)) {
                        c32471a2 = new C32471a2(C18N.A0w(listA0N, 2), C18N.A0w(listA0N, 1));
                        mapA0w.put(file2, c32471a2);
                    }
                }
            } else if (str.equals(name)) {
                c32471a2 = C32471a2.A02;
                mapA0w.put(file2, c32471a2);
            }
        }
        return mapA0w;
    }
}
