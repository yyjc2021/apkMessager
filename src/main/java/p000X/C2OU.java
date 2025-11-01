package p000X;

import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.stash.core.FileStash;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2OU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2OU extends AbstractC89994Hs {
    public static final long A04;
    public static final long A05;
    public final C0Js A00;
    public final FileStash A01;
    public final Set A02;
    public volatile long A03;

    static {
        long millis = TimeUnit.HOURS.toMillis(4L);
        A05 = millis;
        A04 = (-2) * millis;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2OU(FileStash fileStash) {
        super(fileStash);
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        this.A01 = fileStash;
        this.A00 = realtimeSinceBootClock;
        this.A02 = ConcurrentHashMap.newKeySet();
        this.A03 = A04;
    }

    @Override // p000X.AbstractC89994Hs
    public File A02(String str) {
        if (this.A03 == A04 || this.A02.contains(str)) {
            return this.A01.getFile(str);
        }
        return null;
    }

    @Override // p000X.AbstractC89994Hs
    public File A03(String str) {
        this.A02.add(str);
        return this.A01.insertFile(str);
    }

    @Override // p000X.AbstractC89994Hs
    public OutputStream A05(final String str) {
        this.A02.add(str);
        final OutputStream outputStreamWrite = this.A01.write(str);
        return new LAB(this, outputStreamWrite, str) { // from class: X.5Gt
            public final OutputStream A00;
            public final String A01;
            public final /* synthetic */ C2OU A02;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(outputStreamWrite);
                C24750yX.A0G(outputStreamWrite, 3);
                this.A02 = this;
                this.A01 = str;
                this.A00 = outputStreamWrite;
            }

            @Override // p000X.LAB, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.A00.close();
                this.A02.A02.add(this.A01);
            }
        };
    }

    @Override // p000X.AbstractC89994Hs
    public void A06(String str, byte[] bArr) {
        this.A01.write(str, bArr);
        this.A02.add(str);
    }

    @Override // p000X.AbstractC89994Hs
    public boolean A07(String str) {
        this.A02.remove(str);
        return this.A01.remove(str);
    }

    @Override // p000X.AbstractC89994Hs
    public boolean A08(String str, int i) {
        this.A02.remove(str);
        return this.A01.remove(str, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[Catch: all -> 0x0040, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:6:0x0019, B:8:0x0024, B:12:0x0039), top: B:18:0x0019 }] */
    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Set getAllKeys() {
        Set set;
        LinkedHashSet linkedHashSet;
        C0Js c0Js = this.A00;
        long jNow = c0Js.now();
        long jNow2 = c0Js.now() - this.A03;
        long j = A05;
        if (jNow2 > j) {
            Set set2 = this.A02;
            C24750yX.A0B(set2);
            synchronized (set2) {
                if (c0Js.now() - this.A03 > j) {
                    set2.clear();
                    set2.addAll(this.A01.getAllKeys());
                    this.A03 = jNow;
                }
            }
            set = this.A02;
            C24750yX.A0B(set);
            synchronized (set) {
                linkedHashSet = new LinkedHashSet(set);
            }
            return linkedHashSet;
        }
        set = this.A02;
        C24750yX.A0B(set);
        synchronized (set) {
        }
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public int getItemCount() {
        return (this.A03 != A04 ? this.A02 : getAllKeys()).size();
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public boolean hasKey(String str) {
        C24750yX.A0G(str, 0);
        boolean z = this.A03 != A04;
        Set set = this.A02;
        if (z) {
            return set.contains(str);
        }
        if (!set.contains(str)) {
            if (!this.A01.hasKey(str)) {
                return false;
            }
            set.add(str);
        }
        return true;
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public boolean removeAll() {
        this.A02.clear();
        return this.A01.removeAll();
    }
}
