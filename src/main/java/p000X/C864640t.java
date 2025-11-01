package p000X;

import android.net.Uri;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.http.interfaces.RequestPriority;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.40t */
/* loaded from: classes3.dex */
public final class C864640t {
    public static final Integer A0a = C0RG.A00;
    public long A00;
    public C06T A01;
    public RequestPriority A02;
    public C92224Sv A03;
    public ImmutableList A05;
    public Integer A06;
    public Object A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public List A0I;
    public List A0J;
    public boolean A0L;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public volatile C30261Mx A0Z;
    public boolean A0M = true;
    public Integer A07 = C0RG.A00;
    public Integer A08 = A0a;
    public EnumC61472qa A04 = EnumC61472qa.A0D;
    public boolean A0K = true;

    public C864640t() {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.encodedAuthority("rupload.facebook.com");
        this.A0C = builder.toString();
    }

    public static C30261Mx A00(C864640t c864640t) {
        if (c864640t.A0Z == null) {
            synchronized (c864640t) {
                if (c864640t.A0Z == null) {
                    String str = c864640t.A0D;
                    if (str == null) {
                        str = XplatRemoteAsset.UNKNOWN;
                    }
                    c864640t.A0Z = C1NK.A00(c864640t.A02, str);
                }
            }
        }
        return c864640t.A0Z;
    }

    public C864740u A01() {
        A00(this);
        return new C864740u(this);
    }

    public final void A02() {
        A03(RequestPriority.INTERACTIVE);
    }

    public void A03(RequestPriority requestPriority) {
        this.A02 = requestPriority;
        if (this.A0Z != null) {
            C30261Mx c30261Mx = this.A0Z;
            RequestPriority requestPriority2 = this.A02;
            if (requestPriority2 != null) {
                c30261Mx.A01 = requestPriority2;
            }
        }
    }

    public void A04(ImmutableList immutableList) {
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                if (!header.getName().equalsIgnoreCase("Content-Encoding")) {
                    Preconditions.checkArgument("X-".equalsIgnoreCase(header.getName().substring(0, 2)));
                }
            }
        }
        this.A05 = immutableList;
    }

    public void A05(File file, int i, int i2) {
        C92224Sv c92224Sv = new C92224Sv();
        c92224Sv.A02 = file;
        c92224Sv.A03 = null;
        c92224Sv.A01 = i;
        c92224Sv.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c92224Sv;
    }

    public void A06(Integer num) {
        this.A08 = num;
    }

    public void A07(Map map) {
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new BasicNameValuePair((String) entry.getKey(), String.valueOf(entry.getValue())));
        }
        Iterator it = immutableMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            Optional optional = (Optional) entryA13.getValue();
            if (optional.isPresent()) {
                arrayList.add(new BasicNameValuePair(AnonymousClass001.A0j(entryA13), String.valueOf(optional.get())));
            }
        }
        this.A0J = arrayList;
    }
}
