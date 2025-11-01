package p000X;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothSocket;
import com.facebook.common.dextricks.Constants;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.RYl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55048RYl implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3237$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C55048RYl(C51251OoY c51251OoY, UUID uuid, Function1 function1, int i) {
        this.f3237$t = i;
        this.A00 = c51251OoY;
        this.A01 = uuid;
        this.A02 = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C0Es c0Es;
        String str;
        Executor executor;
        Runnable runnable;
        int i = this.f3237$t;
        C51251OoY c51251OoY = (C51251OoY) this.A00;
        Object obj3 = this.A01;
        Function1 function1 = (Function1) this.A02;
        C40354JAx c40354JAx = (C40354JAx) obj;
        final C52859Puf c52859Puf = (C52859Puf) obj2;
        AbstractC22360AkL.A1O(c40354JAx, c52859Puf);
        if (i == 0) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("-----------------------------");
            sbA0k.append('\n');
            sbA0k.append("Device config retrieved for TCP");
            sbA0k.append('\n');
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Service UUID: ");
            sbA0k2.append(c40354JAx.A0C);
            AnonymousClass001.A1H(sbA0k, sbA0k2);
            sbA0k.append('\n');
            final String str2 = c40354JAx.A09;
            AbstractC93764aE.A17("IP Address: ", str2, sbA0k);
            sbA0k.append('\n');
            AbstractC93764aE.A17("Firmware Version: ", c40354JAx.A07, sbA0k);
            sbA0k.append('\n');
            c0Es = C0Es.A00;
            str = "lam:LinkedAppManager";
            AbstractC51209Omj.A00("lam:LinkedAppManager", sbA0k.toString());
            final C52722PsF c52722PsF = (C52722PsF) c51251OoY.A0A.get(obj3);
            if (c52722PsF != null) {
                final C55046RYj c55046RYj = new C55046RYj(function1, 19);
                AbstractC51209Omj.A00("lam:LinkedDeviceManager", AbstractC10760Rg.A0Z("connectSecureTcpSocket ipAddress=", str2));
                executor = c52722PsF.A09;
                runnable = new Runnable() { // from class: X.RVA
                    public static final String __redex_internal_original_name = "LinkedDeviceManager$$ExternalSyntheticLambda13";

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        C52722PsF c52722PsF2 = c52722PsF;
                        Function1 function12 = c55046RYj;
                        String str3 = str2;
                        C52859Puf c52859Puf2 = c52859Puf;
                        try {
                            Socket socket = new Socket();
                            socket.setSoTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                            if (!C18960nH.A01.BYv(3) && Plm.A00) {
                                C18960nH.A0F("lam:LinkedDeviceManager", "Connecting to TCP socket...");
                            }
                            ArrayDeque arrayDeque = c52722PsF2.A07;
                            arrayDeque.add(new C55043RYg(socket, 16));
                            socket.connect(new InetSocketAddress(str3, 20203));
                            AbstractC51209Omj.A00("lam:LinkedDeviceManager", "CONNECTED to TCP socket...");
                            C53914QiW c53914QiW = c52722PsF2.A03;
                            if (c53914QiW == null) {
                                AbstractC51209Omj.A00("lam:LinkedDeviceManager", "connectSecureTcpSocket: Creating LinkedDevice object");
                                c53914QiW = new C53914QiW(c52722PsF2.A02, c52722PsF2.A08, new C51173OlY(c52722PsF2, 23), new C51173OlY(c52722PsF2, 24), function12, new C51239Oo3(c52722PsF2, 5));
                                c52722PsF2.A03 = c53914QiW;
                            }
                            Integer num = C0RG.A01;
                            if (str3 == null) {
                                str3 = "ip not provided";
                            }
                            C24750yX.A0G(num, 1);
                            c53914QiW.A03(new P70(EnumC39776Iuj.A04, new BufferedInputStream(socket.getInputStream(), Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED), new BufferedOutputStream(socket.getOutputStream(), Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED), num, str3), c52859Puf2);
                            arrayDeque.add(new C55043RYg(c52722PsF2, 17));
                        } catch (IOException e) {
                            C18960nH.A0Q("lam:LinkedDeviceManager", e, "Failed to connect to tcp socket");
                            function12.invoke(EnumC52208Pfx.A06);
                        }
                    }
                };
                executor.execute(runnable);
            }
            C18960nH.A0H(str, "Unable to get current LinkedDeviceManager", null);
            function1.invoke(EnumC52208Pfx.A06);
            return c0Es;
        }
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        sbA0k3.append("-----------------------------");
        sbA0k3.append('\n');
        sbA0k3.append("Device config retrieved for BTC");
        sbA0k3.append('\n');
        StringBuilder sbA0k4 = AnonymousClass001.A0k();
        sbA0k4.append("Service UUID: ");
        final UUID uuid = c40354JAx.A0C;
        sbA0k4.append(uuid);
        AnonymousClass001.A1H(sbA0k3, sbA0k4);
        sbA0k3.append('\n');
        final String str3 = c40354JAx.A01;
        AbstractC93764aE.A17("BTC Address: ", str3, sbA0k3);
        sbA0k3.append('\n');
        AbstractC93764aE.A17("Firmware Version: ", c40354JAx.A07, sbA0k3);
        sbA0k3.append('\n');
        c0Es = C0Es.A00;
        str = "lam:LinkedAppManager";
        AbstractC51209Omj.A00("lam:LinkedAppManager", sbA0k3.toString());
        if (str3 != null) {
            final C52722PsF c52722PsF2 = (C52722PsF) c51251OoY.A0A.get(obj3);
            if (c52722PsF2 != null) {
                final C55046RYj c55046RYj2 = new C55046RYj(function1, 15);
                C24750yX.A0G(uuid, 1);
                final BluetoothAdapter adapter = c52722PsF2.A00.getAdapter();
                if (!adapter.isEnabled()) {
                    C18960nH.A0H("lam:LinkedDeviceManager", "Bluetooth is not enabled", null);
                    c55046RYj2.invoke(EnumC52208Pfx.A02);
                }
                String strA0Z = AbstractC10760Rg.A0Z("Attempting to connect to remote device at ...", C0CQ.A03(str3, 6));
                if (!C18960nH.A01.BYv(3) && Plm.A00) {
                    C18960nH.A0F("lam:LinkedDeviceManager", strA0Z);
                }
                executor = c52722PsF2.A09;
                runnable = new Runnable() { // from class: X.RVj
                    public static final String __redex_internal_original_name = "LinkedDeviceManager$$ExternalSyntheticLambda4";

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        String str4;
                        BluetoothAdapter bluetoothAdapter = adapter;
                        String str5 = str3;
                        Function1 function12 = c55046RYj2;
                        C52722PsF c52722PsF3 = c52722PsF2;
                        UUID uuid2 = uuid;
                        C52859Puf c52859Puf2 = c52859Puf;
                        try {
                            BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = bluetoothAdapter.getRemoteDevice(str5).createRfcommSocketToServiceRecord(UUID.fromString(C18M.A00(265)));
                            if (bluetoothSocketCreateRfcommSocketToServiceRecord != null) {
                                AbstractC51209Omj.A00("lam:LinkedDeviceManager", "Connecting to bluetooth socket...");
                                ArrayDeque arrayDeque = c52722PsF3.A07;
                                arrayDeque.add(new C55043RYg(bluetoothSocketCreateRfcommSocketToServiceRecord, 19));
                                bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
                                AbstractC51209Omj.A00("lam:LinkedDeviceManager", "CONNECTED to bluetooth socket...");
                                bluetoothSocketCreateRfcommSocketToServiceRecord.getOutputStream().write(QTK.A01(uuid2));
                                C53914QiW c53914QiW = c52722PsF3.A03;
                                if (c53914QiW == null) {
                                    AbstractC51209Omj.A00("lam:LinkedDeviceManager", "connectSecureBtcSocket: Creating LinkedDevice object");
                                    c53914QiW = new C53914QiW(c52722PsF3.A02, c52722PsF3.A08, new C51173OlY(c52722PsF3, 21), new C51173OlY(c52722PsF3, 22), function12, new C51239Oo3(c52722PsF3, 4));
                                    c52722PsF3.A03 = c53914QiW;
                                }
                                c53914QiW.A03(Q91.A00(bluetoothSocketCreateRfcommSocketToServiceRecord), c52859Puf2);
                                arrayDeque.add(new C55043RYg(c52722PsF3, 20));
                            }
                        } catch (IOException e) {
                            e = e;
                            str4 = "Failed to connect to BTC RFCOMM socket";
                            C18960nH.A0Q("lam:LinkedDeviceManager", e, str4);
                            function12.invoke(EnumC52208Pfx.A06);
                        } catch (SecurityException e2) {
                            e = e2;
                            str4 = "Failed to connect to BTC RFCOMM socket due to SecurityException";
                            C18960nH.A0Q("lam:LinkedDeviceManager", e, str4);
                            function12.invoke(EnumC52208Pfx.A06);
                        }
                    }
                };
                executor.execute(runnable);
            }
            C18960nH.A0H(str, "Unable to get current LinkedDeviceManager", null);
            function1.invoke(EnumC52208Pfx.A06);
            return c0Es;
        }
        return c0Es;
    }
}
