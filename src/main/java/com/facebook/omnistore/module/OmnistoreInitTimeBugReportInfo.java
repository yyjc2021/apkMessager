package com.facebook.omnistore.module;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AnonymousClass001;
import p000X.C17980lP;
import p000X.C199999cw;
import p000X.C272118f;
import p000X.C45U;
import p000X.InterfaceC876346d;
import p000X.LVO;
import p000X.LVP;
import p000X.MMV;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public class OmnistoreInitTimeBugReportInfo implements InterfaceC876346d {
    public final C17980lP mClock = (C17980lP) C272118f.A01(65752);
    public final ArrayList mInitTimes = AnonymousClass001.A0t();
    public final String OMNISTORE_INIT_INFO_FILENAME = "omnistore_init_json.txt";

    /* renamed from: _UL__ULSEP_com_facebook_omnistore_module_OmnistoreInitTimeBugReportInfo_ULSEP_FACTORY_METHOD */
    public static final OmnistoreInitTimeBugReportInfo m307xf342ae4d(int i, C45U c45u, Object obj) {
        return new OmnistoreInitTimeBugReportInfo();
    }

    private void logPoint(String str) {
        ArrayList arrayList = this.mInitTimes;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C199999cw c199999cw = new C199999cw();
        c199999cw.A00 = jCurrentTimeMillis;
        c199999cw.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayList.add(c199999cw);
    }

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (this.mInitTimes.isEmpty()) {
            return new LVO("No omnistore initialization events available");
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.mInitTimes.iterator();
        while (it.hasNext()) {
            C199999cw c199999cw = (C199999cw) it.next();
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            try {
                jSONObjectA15.put("time", c199999cw.A00);
                jSONObjectA15.put("event", c199999cw.A01);
                jSONArray.put(jSONObjectA15);
            } catch (JSONException e) {
                throw new IOException(e);
            }
        }
        PrintWriter printWriter = new PrintWriter(file);
        try {
            printWriter.print(jSONArray.toString());
            printWriter.close();
            return LVP.A00;
        } catch (Throwable th) {
            try {
                printWriter.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "omnistore_init_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "OmnistoreInitTime";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
