package p000X;

import java.util.Arrays;

/* loaded from: classes5.dex */
public final class AG1 implements InterfaceC22218Ahv {
    @Override // p000X.InterfaceC22218Ahv
    public void AMZ(String str, String str2, Object... objArr) {
        C24750yX.A0G(str2, 1);
        Arrays.copyOf(objArr, objArr.length);
    }

    @Override // p000X.InterfaceC22218Ahv
    public void AMa(Throwable th, Object... objArr) {
        Arrays.copyOf(objArr, 1);
    }

    @Override // p000X.InterfaceC22218Ahv
    public void AS6(String str, String str2, Object... objArr) {
        C24750yX.A0G(str2, 1);
        C18960nH.A0N(str, str2, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // p000X.InterfaceC22218Ahv
    public void AS7(String str, String str2, Throwable th, Object... objArr) {
        C24750yX.A0G(str2, 2);
        C18960nH.A0K(str, str2, th, Arrays.copyOf(objArr, 0));
    }

    @Override // p000X.InterfaceC22218Ahv
    public void DLT(String str, String str2, Object... objArr) {
        C18960nH.A0O(str, str2, Arrays.copyOf(objArr, objArr.length));
    }
}
