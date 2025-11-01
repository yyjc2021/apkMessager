package p000X;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LLP extends Fragment implements AnonymousClass117 {
    public static final String __redex_internal_original_name = "RageShakeListenerFragment";
    public LLA A00;
    public int A01;
    public long A02;
    public long A03;
    public final C24930ys A04;

    public LLP() {
        C24930ys c24930ys = new C24930ys();
        c24930ys.A03 = new C25090zq();
        c24930ys.A02 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c24930ys;
    }

    @Override // p000X.AnonymousClass117
    public void BS9() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = jElapsedRealtime - this.A02 < 500 ? this.A01 + 1 : 1;
        this.A01 = i;
        this.A02 = jElapsedRealtime;
        if (i < 2 || getParentFragmentManager().A0a("dump_debug_info_dialog_fragment") != null) {
            return;
        }
        if (this.A02 - this.A03 > 1000) {
            this.A00.A0x(getParentFragmentManager(), "dump_debug_info_dialog_fragment");
            new Thread(new O7N(this)).start();
            return;
        }
        C24930ys c24930ys = this.A04;
        Sensor sensor = c24930ys.A00;
        if (sensor != null) {
            c24930ys.A03.A00();
            c24930ys.A01.unregisterListener(c24930ys, sensor);
            C0CC.A00.A06(c24930ys, sensor);
            c24930ys.A01 = null;
            c24930ys.A00 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-160884726);
        super.onCreate(bundle);
        this.A00 = new LLA();
        C0DX.A08(-2074729308, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1919433724);
        super.onPause();
        C24930ys c24930ys = this.A04;
        Sensor sensor = c24930ys.A00;
        if (sensor != null) {
            c24930ys.A03.A00();
            c24930ys.A01.unregisterListener(c24930ys, sensor);
            C0CC.A00.A06(c24930ys, sensor);
            c24930ys.A01 = null;
            c24930ys.A00 = null;
        }
        if (getParentFragmentManager().A0a("dump_debug_info_dialog_fragment") != null) {
            C0A7 c0a7A0F = ECF.A0F(getParentFragmentManager());
            c0a7A0F.A0L(this.A00);
            c0a7A0F.A06();
        }
        C0DX.A08(-846301003, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-878129247);
        super.onResume();
        this.A03 = SystemClock.elapsedRealtime();
        SensorManager sensorManager = (SensorManager) requireActivity().getSystemService("sensor");
        C24930ys c24930ys = this.A04;
        if (c24930ys.A00 == null) {
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            c24930ys.A00 = defaultSensor;
            if (defaultSensor != null) {
                c24930ys.A01 = sensorManager;
                C0OL.A01(defaultSensor, c24930ys, sensorManager, 1);
            }
        }
        C0DX.A08(989473941, iA02);
    }
}
