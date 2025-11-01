package com.facebook.proxygen;

import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0DX;

/* loaded from: classes11.dex */
public class TraceEvent extends NativeHandleImpl {
    public final long mEnd;
    public final int mID;
    public final String mName;
    public final int mParentID;
    public final long mStart;

    public TraceEvent(String str) {
        this.mName = str;
        this.mID = 0;
        this.mParentID = 0;
        this.mStart = 0L;
        this.mEnd = 0L;
    }

    public native void close();

    public void finalize() {
        int iA03 = C0DX.A03(1705944894);
        close();
        C0DX.A09(1066213217, iA03);
    }

    public long getEnd() {
        return this.mEnd;
    }

    public int getId() {
        return this.mID;
    }

    public native Map getMetaData();

    public String getName() {
        return this.mName;
    }

    public int getParentID() {
        return this.mParentID;
    }

    public long getStart() {
        return this.mStart;
    }

    public String toPrettyJson() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{\n  \"name\":\"");
        sbA0k.append(this.mName);
        sbA0k.append("\",\n  \"id\":");
        sbA0k.append(this.mID);
        sbA0k.append(",\n  \"parentID\":");
        sbA0k.append(this.mParentID);
        sbA0k.append(",\n  \"start\":");
        sbA0k.append(this.mStart);
        sbA0k.append(",\n  \"end\":");
        sbA0k.append(this.mEnd);
        stringBuffer.append(AnonymousClass001.A0e(",\n  \"metaData\":{\n", sbA0k));
        Iterator itA12 = AnonymousClass001.A12(getMetaData());
        boolean z = true;
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (!z) {
                stringBuffer.append(",\n");
            }
            stringBuffer.append(AbstractC10760Rg.A0k("    \"", AnonymousClass001.A0j(entryA13), "\":\""));
            int length = AnonymousClass001.A0i(entryA13).length();
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            String strA0i = AnonymousClass001.A0i(entryA13);
            if (length > 100) {
                sbA0k2.append(strA0i.substring(0, 97));
                str = "...\"";
            } else {
                sbA0k2.append(strA0i);
                str = "\"";
            }
            stringBuffer.append(AnonymousClass001.A0e(str, sbA0k2));
            z = false;
        }
        stringBuffer.append("\n  }\n}");
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TraceEvent(name='");
        sbA0k.append(this.mName);
        sbA0k.append("', id='");
        sbA0k.append(this.mID);
        sbA0k.append("', parentID='");
        sbA0k.append(this.mParentID);
        sbA0k.append("', start='");
        sbA0k.append(this.mStart);
        sbA0k.append("', end='");
        sbA0k.append(this.mEnd);
        stringBuffer.append(AnonymousClass001.A0e("', metaData='{", sbA0k));
        Iterator itA12 = AnonymousClass001.A12(getMetaData());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            stringBuffer.append(AbstractC10760Rg.A0x(AnonymousClass001.A0j(entryA13), ": ", AnonymousClass001.A0i(entryA13), ", "));
        }
        stringBuffer.append("}')");
        return stringBuffer.toString();
    }

    public TraceEvent(String str, int i, int i2, long j, long j2) {
        this.mName = str;
        this.mID = i;
        this.mParentID = i2;
        this.mStart = j;
        this.mEnd = j2;
    }
}
