package com.facebook.quicklog.module;

import android.app.Activity;
import android.os.Bundle;
import android.os.Environment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RC;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C272118f;
import p000X.C30971Qq;
import p000X.C70083Jc;

/* loaded from: classes9.dex */
public class QPLRecorderDumpActivity extends Activity {
    public final C30971Qq A00 = (C30971Qq) C272118f.A01(16603);

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws IOException {
        ArrayList arrayListA0v;
        String str;
        String strA00;
        int i;
        int iA00 = C0DX.A00(194447193);
        if (AbstractC44815L6u.A1T(this)) {
            super.onCreate(bundle);
            List list = this.A00.A08;
            synchronized (list) {
                arrayListA0v = AnonymousClass001.A0v(list);
                list.clear();
            }
            try {
                JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                Iterator it = arrayListA0v.iterator();
                while (it.hasNext()) {
                    jSONArrayA12.put(((C70083Jc) it.next()).A00());
                }
                synchronized (C0RC.class) {
                }
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                File fileCreateTempFile = File.createTempFile("qpl_event_records", null, externalStorageDirectory);
                FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileCreateTempFile);
                try {
                    new PrintWriter((OutputStream) fileOutputStreamA0b, true).println(jSONArrayA12.toString());
                    fileOutputStreamA0b.close();
                    fileCreateTempFile.renameTo(AnonymousClass001.A0F(externalStorageDirectory, "qpl_event_records"));
                } catch (Throwable th) {
                    fileOutputStreamA0b.close();
                    fileCreateTempFile.renameTo(AnonymousClass001.A0F(externalStorageDirectory, "qpl_event_records"));
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                str = "QPLSocketPublishListener";
                strA00 = "Unable to write records to file.";
                C18960nH.A0Q(str, e, strA00);
                finish();
                i = -1772671820;
                C0DX.A07(i, iA00);
            } catch (JSONException e2) {
                e = e2;
                str = "QPLSocketPublishListener";
                strA00 = C18M.A00(861);
                C18960nH.A0Q(str, e, strA00);
                finish();
                i = -1772671820;
                C0DX.A07(i, iA00);
            }
            finish();
            i = -1772671820;
        } else {
            finish();
            i = 998136144;
        }
        C0DX.A07(i, iA00);
    }
}
