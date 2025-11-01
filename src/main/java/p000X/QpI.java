package p000X;

import android.content.SharedPreferences;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public final class QpI implements SharedPreferences.Editor {
    public SharedPreferences.Editor A00;
    public SharedPreferencesC54106QpJ A01;
    public List A02;
    public AtomicBoolean A03;

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            default:
                return 5;
        }
    }

    private void A01() {
        if (this.A03.getAndSet(false)) {
            SharedPreferencesC54106QpJ sharedPreferencesC54106QpJ = this.A01;
            Iterator itA0v = C18O.A0v(sharedPreferencesC54106QpJ.getAll());
            while (itA0v.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0v);
                if (!this.A02.contains(strA0h) && !SharedPreferencesC54106QpJ.A05(strA0h)) {
                    this.A00.remove(sharedPreferencesC54106QpJ.A06(strA0h));
                }
            }
        }
    }

    private void A02() {
        SharedPreferencesC54106QpJ sharedPreferencesC54106QpJ = this.A01;
        Iterator it = sharedPreferencesC54106QpJ.A04.iterator();
        while (it.hasNext()) {
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) it.next();
            Iterator it2 = this.A02.iterator();
            while (it2.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC54106QpJ, AnonymousClass001.A0h(it2));
            }
        }
    }

    private void A03(String str, byte[] bArr) {
        SharedPreferencesC54106QpJ sharedPreferencesC54106QpJ = this.A01;
        if (SharedPreferencesC54106QpJ.A05(str)) {
            throw new SecurityException(AbstractC10760Rg.A0Z(str, " is a reserved key for the encryption keyset."));
        }
        this.A02.add(str);
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strA06 = sharedPreferencesC54106QpJ.A06(str);
            Pair pairA0e = AbstractC36435HSq.A0e(strA06, AbstractC53825Qgo.A00(sharedPreferencesC54106QpJ.A01.ARB(bArr, AbstractC50863Ofy.A1W(strA06))));
            this.A00.putString((String) pairA0e.first, (String) pairA0e.second);
        } catch (GeneralSecurityException e) {
            throw new SecurityException(AbstractC10760Rg.A1C("Could not encrypt data: ", e), e);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        A01();
        this.A00.apply();
        A02();
        this.A02.clear();
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        this.A03.set(true);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        A01();
        try {
            return this.A00.commit();
        } finally {
            A02();
            this.A02.clear();
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        byteBufferAllocate.putInt(A00(C0RG.A0j));
        byteBufferAllocate.put(z ? (byte) 1 : (byte) 0);
        A03(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putInt(A00(C0RG.A0Y));
        byteBufferAllocate.putFloat(f);
        A03(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putInt(A00(C0RG.A0C));
        byteBufferAllocate.putInt(i);
        A03(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        byteBufferAllocate.putInt(A00(C0RG.A0N));
        byteBufferAllocate.putLong(j);
        A03(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        if (str2 == null) {
            str2 = "__NULL__";
        }
        byte[] bArrA1W = AbstractC50863Ofy.A1W(str2);
        int length = bArrA1W.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
        byteBufferAllocate.putInt(A00(C0RG.A00));
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.put(bArrA1W);
        A03(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set set) {
        Set set2 = set;
        if (set == null) {
            C0SN c0sn = new C0SN();
            c0sn.add("__NULL__");
            set2 = c0sn;
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(set2.size());
        int size = set2.size() * 4;
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            byte[] bArrA1W = AbstractC50863Ofy.A1W(AnonymousClass001.A0h(it));
            arrayListA0u.add(bArrA1W);
            size += bArrA1W.length;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
        byteBufferAllocate.putInt(A00(C0RG.A01));
        Iterator it2 = arrayListA0u.iterator();
        while (it2.hasNext()) {
            byte[] bArr = (byte[]) it2.next();
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        A03(str, byteBufferAllocate.array());
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        SharedPreferencesC54106QpJ sharedPreferencesC54106QpJ = this.A01;
        if (SharedPreferencesC54106QpJ.A05(str)) {
            throw new SecurityException(AbstractC10760Rg.A0Z(str, " is a reserved key for the encryption keyset."));
        }
        this.A00.remove(sharedPreferencesC54106QpJ.A06(str));
        this.A02.add(str);
        return this;
    }
}
