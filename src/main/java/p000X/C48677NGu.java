package p000X;

import android.net.Uri;
import com.facebook.bugreporter.core.model.BugReport;
import com.facebook.bugreporter.core.model.BugReportExtraData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.NGu */
/* loaded from: classes9.dex */
public final class C48677NGu {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A06;
    public long A07;
    public Uri A08;
    public BugReportExtraData A0A;
    public FN1 A0B;
    public ImmutableMap A0C;
    public ImmutableMap A0D;
    public ImmutableMap A0E;
    public AttachmentCounter A0F;
    public AttachmentCounter A0G;
    public AttachmentCounter A0H;
    public AttachmentCounter A0I;
    public BugReportAttachment A0J;
    public Boolean A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0b;
    public String A0c;
    public String A0d;
    public String A0f;
    public String A0g;
    public String A0h;
    public String A0i;
    public String A0j;
    public String A0k;
    public String A0l;
    public String A0m;
    public String A0n;
    public String A0o;
    public String A0p;
    public String A0q;
    public String A0r;
    public String A0s;
    public String A0t;
    public HashSet A0u;
    public List A0v;
    public List A0w;
    public List A0x;
    public List A0y;
    public List A0z;
    public Map A10;
    public boolean A11;
    public boolean A12;
    public boolean A13;
    public boolean A14;
    public Uri A09 = ECG.A06(new Uri.Builder());
    public long A05 = -1;
    public String A0e = "";
    public String A0a = "";
    public String A0W = "";

    public C48677NGu() {
        SerialDescriptor serialDescriptor = AttachmentCounter.A01;
        this.A0F = AttachmentCounter.Companion.A00();
        this.A0G = AttachmentCounter.Companion.A00();
        this.A0H = AttachmentCounter.Companion.A00();
        this.A0I = AttachmentCounter.Companion.A00();
    }

    public static final void A00(C48677NGu c48677NGu) {
        Map map = c48677NGu.A10;
        if (map instanceof ImmutableMap) {
            c48677NGu.A05(map);
        }
        Map mapA0w = c48677NGu.A10;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
            c48677NGu.A10 = mapA0w;
        }
        mapA0w.put("original_screenshot_removed_or_replaced", "true");
    }

    @NeverInline
    public final ImmutableList A01() {
        ImmutableList immutableListA0Z = AbstractC44815L6u.A0Z(this.A0w);
        C24750yX.A0C(immutableListA0Z);
        return immutableListA0Z;
    }

    @NeverInline
    public final ImmutableList A02() {
        ImmutableList immutableListA0Z = AbstractC44815L6u.A0Z(this.A0z);
        C24750yX.A0E(immutableListA0Z);
        return immutableListA0Z;
    }

    public final void A03(BugReport bugReport) {
        this.A09 = bugReport.A09;
        this.A0X = bugReport.A0c;
        this.A08 = bugReport.A08;
        this.A0D = AbstractC44812L6r.A0u(bugReport.A0J);
        this.A0C = AbstractC44812L6r.A0u(bugReport.A0I);
        ImmutableList immutableList = bugReport.A0G;
        this.A0u = immutableList == null ? null : C18N.A0y(immutableList);
        this.A06 = bugReport.A06;
        this.A0T = bugReport.A0Y;
        this.A0R = bugReport.A0W;
        this.A0Y = bugReport.A0d;
        this.A0c = bugReport.A0h;
        this.A0P = bugReport.A0U;
        this.A0Q = bugReport.A0V;
        this.A0b = bugReport.A0g;
        this.A0g = bugReport.A0l;
        this.A0f = bugReport.A0k;
        FN1 fn1 = bugReport.A0B;
        if (fn1 == null) {
            fn1 = FN1.A08;
        }
        this.A0B = fn1;
        this.A0E = AbstractC44812L6r.A0u(bugReport.A0K);
        this.A0V = bugReport.A0a;
        this.A03 = bugReport.A03;
        this.A0t = bugReport.A11;
        this.A0N = bugReport.A0S;
        this.A0s = bugReport.A10;
        this.A13 = bugReport.A14;
        this.A0O = bugReport.A0T;
        String str = bugReport.A0Z;
        if (str == null) {
            str = "";
        }
        this.A0U = str;
        this.A0d = bugReport.A0i;
        this.A0h = bugReport.A0n;
        this.A0J = bugReport.A0Q;
        this.A0r = bugReport.A0z;
        this.A11 = bugReport.A12;
        this.A0i = bugReport.A0q;
        this.A0j = bugReport.A0r;
        this.A0m = bugReport.A0u;
        this.A0k = bugReport.A0s;
        this.A0l = bugReport.A0t;
        this.A05 = bugReport.A05;
        this.A0A = bugReport.A0A;
        this.A02 = bugReport.A02;
        this.A01 = bugReport.A01;
        this.A00 = bugReport.A00;
        String str2 = bugReport.A0j;
        if (str2 == null) {
            str2 = "";
        }
        this.A0e = str2;
        String str3 = bugReport.A0f;
        if (str3 == null) {
            str3 = "";
        }
        this.A0a = str3;
        String str4 = bugReport.A0b;
        if (str4 == null) {
            str4 = "";
        }
        this.A0W = str4;
        this.A10 = AbstractC44812L6r.A0u(bugReport.A0L);
        String str5 = bugReport.A0e;
        if (str5 == null) {
            str5 = "";
        }
        this.A0Z = str5;
        this.A0n = bugReport.A0v;
        this.A0o = bugReport.A0w;
        this.A0q = bugReport.A0y;
        this.A0p = bugReport.A0x;
        this.A0K = bugReport.A0R;
        this.A14 = bugReport.A15;
        this.A0S = bugReport.A0X;
        this.A12 = bugReport.A13;
        this.A04 = bugReport.A04;
        this.A07 = bugReport.A07;
        AttachmentCounter attachmentCounterA00 = bugReport.A0M;
        if (attachmentCounterA00 == null) {
            SerialDescriptor serialDescriptor = AttachmentCounter.A01;
            attachmentCounterA00 = AttachmentCounter.Companion.A00();
        }
        this.A0F = attachmentCounterA00;
        AttachmentCounter attachmentCounterA002 = bugReport.A0N;
        if (attachmentCounterA002 == null) {
            SerialDescriptor serialDescriptor2 = AttachmentCounter.A01;
            attachmentCounterA002 = AttachmentCounter.Companion.A00();
        }
        this.A0G = attachmentCounterA002;
        AttachmentCounter attachmentCounterA003 = bugReport.A0O;
        if (attachmentCounterA003 == null) {
            SerialDescriptor serialDescriptor3 = AttachmentCounter.A01;
            attachmentCounterA003 = AttachmentCounter.Companion.A00();
        }
        this.A0H = attachmentCounterA003;
        AttachmentCounter attachmentCounterA004 = bugReport.A0P;
        if (attachmentCounterA004 == null) {
            SerialDescriptor serialDescriptor4 = AttachmentCounter.A01;
            attachmentCounterA004 = AttachmentCounter.Companion.A00();
        }
        this.A0I = attachmentCounterA004;
        ImmutableList immutableList2 = bugReport.A0D;
        this.A0w = immutableList2 == null ? AnonymousClass001.A0t() : AbstractC29301Ir.A02(immutableList2);
        ImmutableList immutableList3 = bugReport.A0H;
        this.A0z = immutableList3 == null ? AnonymousClass001.A0t() : AnonymousClass001.A0v(immutableList3);
        this.A0M = bugReport.A0p;
        this.A0L = bugReport.A0o;
    }

    @NeverInline
    public final void A04(String str) {
        C24750yX.A0G(str, 0);
        HashSet hashSetA0x = this.A0u;
        if (hashSetA0x == null) {
            hashSetA0x = AnonymousClass001.A0x();
            this.A0u = hashSetA0x;
        }
        hashSetA0x.add(str);
    }

    public final void A05(Map map) {
        if (map != null) {
            HashMap map2 = new HashMap(map);
            Map map3 = this.A10;
            if (map3 != null) {
                map2.putAll(map3);
            }
            this.A10 = map2;
        }
    }
}
