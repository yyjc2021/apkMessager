package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33673Ftb {
    public final InterfaceC36331HOg A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public C33673Ftb(Context context, FbUserSession fbUserSession, EnumC32463FLf enumC32463FLf, InterfaceC36313HNo interfaceC36313HNo, InterfaceC36404HRe interfaceC36404HRe, GC2 gc2, ImmutableList.Builder builder, ImmutableList.Builder builder2, ListenableFuture listenableFuture, ListenableFuture listenableFuture2, ListenableFuture listenableFuture3, String str, String str2, Set set, boolean z, boolean z2, boolean z3) {
        C34747Gee c34747Gee;
        switch (str.hashCode()) {
            case -572410497:
                if (str.equals("Memories")) {
                    C34748Gef c34748Gef = new C34748Gef();
                    c34748Gef.A02 = C1Y9.A02;
                    c34748Gef.A03 = C1YE.A01;
                    c34748Gef.A00 = context;
                    c34748Gef.A05 = interfaceC36313HNo;
                    c34748Gef.A06 = interfaceC36404HRe;
                    c34748Gef.A01 = fbUserSession;
                    c34748Gef.A0I = set;
                    c34748Gef.A04 = enumC32463FLf;
                    c34748Gef.A0D = listenableFuture;
                    c34748Gef.A0E = listenableFuture2;
                    c34748Gef.A0C = listenableFuture3;
                    c34748Gef.A0K = z;
                    c34748Gef.A0L = z2;
                    c34748Gef.A0J = z3;
                    c34748Gef.A0B = builder;
                    c34748Gef.A0A = builder2;
                    c34748Gef.A07 = gc2;
                    c34748Gef.A0H = str2;
                    c34747Gee = c34748Gef;
                    break;
                }
                throw C18P.A0h(str);
            case -445586341:
                if (str.equals("OSShare")) {
                    C34746Ged c34746Ged = new C34746Ged();
                    c34746Ged.A02 = C1Y9.A02;
                    c34746Ged.A03 = C1YE.A01;
                    c34746Ged.A00 = context;
                    c34746Ged.A05 = interfaceC36313HNo;
                    c34746Ged.A06 = interfaceC36404HRe;
                    c34746Ged.A01 = fbUserSession;
                    c34746Ged.A0G = set;
                    c34746Ged.A04 = enumC32463FLf;
                    c34746Ged.A0C = listenableFuture;
                    c34746Ged.A0D = listenableFuture2;
                    c34746Ged.A0B = listenableFuture3;
                    c34746Ged.A0A = builder;
                    c34746Ged.A09 = builder2;
                    c34746Ged.A07 = gc2;
                    c34746Ged.A0F = str2;
                    c34747Gee = c34746Ged;
                    break;
                }
                throw C18P.A0h(str);
            case -156351121:
                if (str.equals("BroadcastFlow")) {
                    C34749Geg c34749Geg = new C34749Geg();
                    c34749Geg.A02 = C1Y9.A02;
                    c34749Geg.A03 = C1YE.A01;
                    c34749Geg.A00 = context;
                    c34749Geg.A05 = interfaceC36313HNo;
                    c34749Geg.A06 = interfaceC36404HRe;
                    c34749Geg.A01 = fbUserSession;
                    c34749Geg.A0P = set;
                    c34749Geg.A04 = enumC32463FLf;
                    c34749Geg.A0G = listenableFuture;
                    c34749Geg.A0H = listenableFuture2;
                    c34749Geg.A0F = listenableFuture3;
                    c34749Geg.A0R = z;
                    c34749Geg.A0Q = z3;
                    c34749Geg.A0E = builder;
                    c34749Geg.A0D = builder2;
                    c34749Geg.A07 = gc2;
                    c34749Geg.A0O = str2;
                    c34747Gee = c34749Geg;
                    break;
                }
                throw C18P.A0h(str);
            case 79145688:
                if (str.equals("Rooms")) {
                    C34747Gee c34747Gee2 = new C34747Gee();
                    c34747Gee2.A02 = C1Y9.A02;
                    c34747Gee2.A03 = C1YE.A01;
                    c34747Gee2.A00 = context;
                    c34747Gee2.A07 = interfaceC36313HNo;
                    c34747Gee2.A08 = interfaceC36404HRe;
                    c34747Gee2.A01 = fbUserSession;
                    c34747Gee2.A0M = set;
                    c34747Gee2.A06 = enumC32463FLf;
                    c34747Gee2.A0F = listenableFuture;
                    c34747Gee2.A0G = listenableFuture2;
                    c34747Gee2.A0E = listenableFuture3;
                    c34747Gee2.A0N = z;
                    c34747Gee2.A0D = builder;
                    c34747Gee2.A0C = builder2;
                    c34747Gee2.A09 = gc2;
                    c34747Gee2.A0L = str2;
                    c34747Gee = c34747Gee2;
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34747Gee;
    }
}
