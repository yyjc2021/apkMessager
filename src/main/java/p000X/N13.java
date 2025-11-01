package p000X;

import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class N13 {
    public final int A00;
    public final int A01;
    public final File A02;
    public final InputStream A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;
    public final Map A0A;

    public N13(File file, InputStream inputStream, String str, String str2, String str3, String str4, Map map, int i, int i2, boolean z, boolean z2) {
        this.A05 = str;
        this.A06 = str2;
        this.A02 = file;
        this.A03 = inputStream;
        this.A00 = i;
        this.A01 = i2;
        this.A0A = map;
        this.A09 = z;
        this.A08 = z2;
        this.A07 = str3;
        this.A04 = str4;
    }

    public ImmutableList A00() {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator itA12 = AnonymousClass001.A12(this.A0A);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            builder.add((Object) new BasicNameValuePair(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13)));
        }
        return builder.build();
    }
}
