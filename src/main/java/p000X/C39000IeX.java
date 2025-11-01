package p000X;

import com.facebook.rsys.netobject.gen.RawDataListener;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IeX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39000IeX extends RawDataListener {
    public final /* synthetic */ C36556HYj A00;

    public C39000IeX(C36556HYj c36556HYj) {
        this.A00 = c36556HYj;
    }

    @Override // com.facebook.rsys.netobject.gen.RawDataListener
    public void onDataReceived(String str, byte[] bArr) {
        C24750yX.A0I(str, bArr);
        Function1 function1 = this.A00.A05.A00;
        C185298nY c185298nY = new C185298nY();
        c185298nY.A00 = str;
        c185298nY.A01 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c185298nY);
    }
}
