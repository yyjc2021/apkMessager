package p000X;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.2oL */
/* loaded from: classes2.dex */
public final class C60252oL {
    public final C0Js A00;
    public final C57662i9 A01;
    public final C60292oP A02;
    public final C0M4 A04 = new C271818c(65824);
    public final C0M4 A08 = new C271818c(65827);
    public final C0M4 A03 = new C271818c(65727);
    public final C0M4 A06 = new C271818c(65950);
    public final C0M4 A05 = new C271818c(68959);
    public final C0M4 A07 = new C271818c(32903);
    public AtomicReference mAppNetSessionIdInfo = new AtomicReference();
    public AtomicReference mClientPublicAddress = new AtomicReference();
    public AtomicReference mServerCluster = new AtomicReference();
    public AtomicReference mServerHostEnc = new AtomicReference();
    public AtomicReference mServerDatetime = new AtomicReference();
    public final Map A09 = Collections.synchronizedMap(new LinkedHashMap<String, String>() { // from class: X.2oN
        public C60272oN() {
            super(16, 0.75f, true);
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 10;
        }
    });

    public C60252oL() {
        C57662i9 c57662i9 = (C57662i9) C272118f.A01(16832);
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        this.A01 = c57662i9;
        this.A00 = c0Js;
        this.A02 = new C60292oP(c0Js, c57662i9);
    }
}
