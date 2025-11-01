package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.wearable.airshield.security.Hash;
import com.facebook.wearable.airshield.stream.CipherBuilder;
import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.datax.Service;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qmm */
/* loaded from: classes10.dex */
public final class C54038Qmm {
    public int A00;
    public CipherBuilder A01;
    public LocalChannel A02;
    public final Handler A03;
    public final C1P1 A04 = new C1P1(50);
    public final C53999QlK A05;
    public final C53590QQe A06;
    public final QR9 A07;
    public final C52852PuX A08;
    public final Connection A09;
    public final Object A0A;
    public final Runnable A0B;
    public final Runnable A0C;
    public final AtomicBoolean A0D;
    public final Function0 A0E;
    public final Function1 A0F;
    public final Function1 A0G;
    public final Function1 A0H;
    public final Looper A0I;
    public final Service A0J;
    public final Object A0K;
    public final Function0 A0L;

    public C54038Qmm(Looper looper, C53999QlK c53999QlK, C52852PuX c52852PuX, Connection connection, Function0 function0, Function0 function02, Function1 function1, Function1 function12, Function1 function13) {
        this.A08 = c52852PuX;
        this.A09 = connection;
        this.A05 = c53999QlK;
        this.A0F = function1;
        this.A0H = function12;
        this.A0G = function13;
        this.A0E = function0;
        this.A0L = function02;
        this.A0I = looper;
        Service service = new Service(5);
        service.onReceived = new C51239Oo3(this, 2);
        service.onConnected = new C51134Oki(21);
        service.onDisconnected = new C51134Oki(22);
        connection.register(service);
        this.A0J = service;
        C55046RYj.A00(this, this.A09);
        QR9 qr9 = new QR9();
        qr9.A06 = null;
        qr9.A02 = null;
        qr9.A04 = null;
        qr9.A05 = null;
        qr9.A01 = null;
        qr9.A03 = null;
        qr9.A00 = null;
        this.A07 = qr9;
        C53590QQe c53590QQe = new C53590QQe();
        c53590QQe.A01 = null;
        c53590QQe.A00 = null;
        this.A06 = c53590QQe;
        this.A0A = AnonymousClass001.A0S();
        this.A0K = AnonymousClass001.A0S();
        this.A0D = AbstractC93744aC.A10();
        this.A03 = looper != null ? new Handler(looper) : null;
        this.A0B = new Runnable() { // from class: X.ROa
            public static final String __redex_internal_original_name = "LinkSetup$$ExternalSyntheticLambda6";

            @Override // java.lang.Runnable
            public final void run() {
                C54038Qmm c54038Qmm = this.A00;
                C18960nH.A0E("LinkSetup", "Encrypt link timed out!");
                c54038Qmm.A01 = null;
                int i = c54038Qmm.A00;
                if (i >= 1) {
                    c54038Qmm.A0G.invoke(new P77("Timed out attempting to encrypt links!"));
                    return;
                }
                int i2 = i + 1;
                c54038Qmm.A00 = i2;
                C18960nH.A0E("LinkSetup", AbstractC10760Rg.A0V("Retrying with new channel! #", i2));
                LocalChannel localChannel = c54038Qmm.A02;
                C24750yX.A0G(localChannel, 0);
                try {
                    localChannel.close();
                } catch (Throwable unused) {
                }
                C55046RYj.A00(c54038Qmm, c54038Qmm.A09);
                C54038Qmm.A01(c54038Qmm, new C55043RYg(c54038Qmm, 12));
            }
        };
        this.A0C = new Runnable() { // from class: X.ROb
            public static final String __redex_internal_original_name = "LinkSetup$$ExternalSyntheticLambda7";

            @Override // java.lang.Runnable
            public final void run() {
                C54038Qmm c54038Qmm = this.A00;
                C18960nH.A0E("LinkSetup", "Set link timed out!");
                c54038Qmm.A0G.invoke(new P79("Timed out attempting to set link!"));
            }
        };
    }

    public static final CipherBuilder A00(C54038Qmm c54038Qmm) {
        CipherBuilder cipherBuilder;
        synchronized (c54038Qmm.A0K) {
            cipherBuilder = c54038Qmm.A01;
            if (cipherBuilder == null) {
                C24750yX.A0G(Rfx.A00, 0);
                cipherBuilder = new CipherBuilder();
                c54038Qmm.A01 = cipherBuilder;
            }
        }
        return cipherBuilder;
    }

    public static final void A01(C54038Qmm c54038Qmm, Function0 function0) {
        Object c0ak;
        try {
            c0ak = function0.invoke();
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 != null) {
            c54038Qmm.A0G.invoke(thA00);
            c54038Qmm.A05();
        }
    }

    public static final void A02(C54038Qmm c54038Qmm, Function1 function1) {
        Hash hash;
        byte[] byteArray;
        byte[] byteArray2;
        C53590QQe c53590QQe = c54038Qmm.A06;
        synchronized (c53590QQe) {
            function1.invoke(c53590QQe);
            Hash hash2 = c53590QQe.A01;
            if (hash2 != null && (byteArray2 = hash2.toByteArray()) != null) {
                A04(byteArray2);
            }
            Hash hash3 = c53590QQe.A00;
            if (hash3 != null && (byteArray = hash3.toByteArray()) != null) {
                A04(byteArray);
            }
            Hash hash4 = c53590QQe.A01;
            if (hash4 != null && (hash = c53590QQe.A00) != null) {
                Handler handler = c54038Qmm.A03;
                if (handler != null) {
                    handler.removeCallbacks(c54038Qmm.A0B);
                }
                Function1 function12 = c54038Qmm.A0F;
                C52851PuW c52851PuW = new C52851PuW();
                c52851PuW.A01 = hash4;
                c52851PuW.A00 = hash;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12.invoke(c52851PuW);
                c54038Qmm.A04.A04(new QNO("Encrypting links successful!"));
            }
        }
    }

    public static final void A03(C54038Qmm c54038Qmm, Function1 function1) {
        UUID uuid;
        EnumC52261PjT enumC52261PjT;
        QR9 qr9 = c54038Qmm.A07;
        synchronized (qr9) {
            function1.invoke(qr9);
            UUID uuid2 = qr9.A06;
            if (uuid2 != null && (uuid = qr9.A05) != null && (enumC52261PjT = qr9.A03) != null && qr9.A04 != null) {
                InterfaceC55743Rnn rd7 = qr9.A02;
                if (rd7 == null) {
                    rd7 = new RD7();
                }
                InterfaceC55743Rnn rd72 = qr9.A01;
                if (rd72 == null) {
                    rd72 = new RD7();
                }
                QNN qnn = qr9.A00;
                if (qnn != null) {
                    Handler handler = c54038Qmm.A03;
                    if (handler != null) {
                        handler.removeCallbacks(c54038Qmm.A0C);
                    }
                    c54038Qmm.A04.A04(new QNO("End link setup successful!"));
                    Function1 function12 = c54038Qmm.A0H;
                    QR6 qr6 = new QR6();
                    qr6.A05 = uuid2;
                    qr6.A04 = uuid;
                    qr6.A02 = rd7;
                    qr6.A01 = rd72;
                    qr6.A03 = enumC52261PjT;
                    qr6.A00 = qnn;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function12.invoke(qr6);
                }
            }
        }
    }

    public static final void A04(byte[] bArr) {
        AbstractC061004r.A06(new C51134Oki(20), bArr);
    }

    public final void A05() {
        synchronized (this.A0A) {
            if (this.A0D.compareAndSet(false, true)) {
                this.A01 = null;
                C53590QQe c53590QQe = this.A06;
                c53590QQe.A01 = null;
                c53590QQe.A00 = null;
                QR9 qr9 = this.A07;
                qr9.A05 = null;
                qr9.A03 = null;
                qr9.A06 = null;
                qr9.A04 = null;
                qr9.A02 = null;
                qr9.A03 = null;
                qr9.A00 = null;
                Handler handler = this.A03;
                if (handler != null) {
                    handler.removeCallbacks(this.A0B);
                    handler.removeCallbacks(this.A0C);
                }
                LocalChannel localChannel = this.A02;
                C24750yX.A0G(localChannel, 0);
                try {
                    localChannel.close();
                } catch (Throwable unused) {
                }
                this.A0J.unregister();
                this.A0L.invoke();
            }
        }
    }

    public final void A06(EnumC52261PjT enumC52261PjT, UUID uuid) {
        if (this.A0D.get()) {
            this.A0G.invoke(new P78("Unable to set link, link setup has been detached"));
            return;
        }
        C52852PuX c52852PuX = this.A08;
        Handler handler = this.A03;
        if (handler != null) {
            handler.postDelayed(this.A0C, c52852PuX.A01);
        }
        this.A05.A09(new C55045RYi(8, uuid, enumC52261PjT, this));
    }
}
