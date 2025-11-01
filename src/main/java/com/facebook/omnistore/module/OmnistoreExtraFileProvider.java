package com.facebook.omnistore.module;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.omnistore.Omnistore;
import com.google.common.p123io.Files;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1BN;
import p000X.C1CL;
import p000X.C1CO;
import p000X.C45U;
import p000X.C58632jz;
import p000X.C58672k4;
import p000X.C59742nS;
import p000X.OXZ;

/* loaded from: classes2.dex */
public class OmnistoreExtraFileProvider implements OXZ {
    public static final Class TAG = OmnistoreExtraFileProvider.class;
    public final C59742nS mOmnistoreComponentHelper = (C59742nS) AbstractC272018e.A05(16874);
    public final C58672k4 mOmnistoreOpenerUtils = (C58672k4) AbstractC272018e.A08(FbInjector.A00(), null, 16846);

    /* renamed from: _UL__ULSEP_com_facebook_omnistore_module_OmnistoreExtraFileProvider_ULSEP_FACTORY_METHOD */
    public static final OmnistoreExtraFileProvider m306x49df0a29(int i, C45U c45u, Object obj) {
        return new OmnistoreExtraFileProvider();
    }

    private Map addDebugFiles(FbUserSession fbUserSession, HashMap map, File file) {
        ArrayList arrayListA0t;
        C58632jz c58632jz = this.mOmnistoreComponentHelper.A00;
        synchronized (c58632jz) {
            Omnistore omnistoreA01 = C58632jz.A01(c58632jz);
            arrayListA0t = AnonymousClass001.A0t();
            if (omnistoreA01 != null) {
                File fileA0F = AnonymousClass001.A0F(file, "omnistore.txt");
                FileOutputStream fileOutputStream = new FileOutputStream(fileA0F);
                try {
                    PrintWriter printWriter = new PrintWriter(fileOutputStream);
                    System.out.println(omnistoreA01.getDebugInfo());
                    printWriter.write(omnistoreA01.getDebugInfo());
                    printWriter.flush();
                    fileOutputStream.close();
                    arrayListA0t.add(fileA0F);
                    for (String str : omnistoreA01.writeBugReport(file.toString())) {
                        arrayListA0t.add(AnonymousClass001.A0G(str));
                    }
                } finally {
                }
            }
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            File file2 = (File) it.next();
            map.put(file2.getName(), Uri.fromFile(file2).toString());
        }
        return map;
    }

    private HashMap addSQLiteFiles(FbUserSession fbUserSession, HashMap map, File file) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C58672k4 c58672k4 = this.mOmnistoreOpenerUtils;
        File databasePath = c58672k4.A01.getDatabasePath(AbstractC10760Rg.A0Z(C58672k4.A00(c58672k4), ".db"));
        File parentFile = databasePath.getParentFile();
        Iterator it = getAllFilesStartWithPrefix(parentFile, databasePath.getName()).iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            File fileA0F = AnonymousClass001.A0F(parentFile, strA0h);
            File fileA01 = AbstractC10760Rg.A01(sanitizeUserId(fbUserSession, strA0h), ".txt", file);
            Files.A03(fileA0F, fileA01);
            C18N.A1L(fileA01, arrayListA0t);
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            File fileA0G = AnonymousClass001.A0G(AnonymousClass001.A0h(it2));
            map.put(fileA0G.getName(), Uri.fromFile(fileA0G).toString());
        }
        return map;
    }

    public static List getAllFilesStartWithPrefix(File file, String str) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String[] list = file.list();
        if (list != null) {
            for (String str2 : list) {
                if (str2.startsWith(str)) {
                    arrayListA0t.add(str2);
                }
            }
        }
        return arrayListA0t;
    }

    private String sanitizeUserId(FbUserSession fbUserSession, String str) {
        return str.replaceAll(AbstractC10760Rg.A0Z(C1CL.A00(fbUserSession).mUserId, "_"), "USER_ID_");
    }

    @Override // p000X.OXZ
    public Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession) {
        HashMap mapA0w = AnonymousClass001.A0w();
        addDebugFiles(fbUserSession, mapA0w, file);
        if (C18N.A1X(C1CO.A08(), 36323938585170872L)) {
            addSQLiteFiles(fbUserSession, mapA0w, file);
        }
        return mapA0w;
    }

    @Override // p000X.OXZ
    public String getName() {
        return "Omnistore";
    }

    public boolean isMemoryIntensive() {
        return false;
    }

    public boolean isUserIdentifiable() {
        return false;
    }

    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }

    @Override // p000X.OXZ
    public boolean shouldSendAsync() {
        C1BN.A06(C18Q.A09());
        return C18N.A1X(C1CO.A08(), 2342153590448390789L);
    }
}
