package p000X;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.facebook.location.platform.api.Location;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import redex.C$StoreFenceHelper;

/* renamed from: X.L8y, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractServiceC44860L8y extends Service {
    public Messenger A00;
    public ExecutorService A01;
    public int A02;
    public final Set A03 = AnonymousClass001.A0x();

    public static OGI A00(Bundle bundle, AbstractServiceC44860L8y abstractServiceC44860L8y, InterfaceC50448OTd interfaceC50448OTd, String str) {
        Set set = abstractServiceC44860L8y.A03;
        synchronized (set) {
            if (set.add(str)) {
                return new OGI(bundle, abstractServiceC44860L8y, interfaceC50448OTd, str);
            }
            C18960nH.A0O("GcmTaskService", "%s: Task already running, won't start another", abstractServiceC44860L8y.getPackageName());
            return null;
        }
    }

    private void A01(int i) {
        Set set = this.A03;
        synchronized (set) {
            this.A02 = i;
            if (set.isEmpty()) {
                stopSelf(this.A02);
            }
        }
    }

    public static void A02(AbstractServiceC44860L8y abstractServiceC44860L8y, String str) {
        Set set = abstractServiceC44860L8y.A03;
        synchronized (set) {
            set.remove(str);
            if (set.isEmpty()) {
                abstractServiceC44860L8y.stopSelf(abstractServiceC44860L8y.A02);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Messenger messenger;
        if (intent == null || !AnonymousClass001.A1W("com.google.android.gms.gcm.ACTION_TASK_READY", intent)) {
            return null;
        }
        synchronized (this) {
            messenger = this.A00;
            if (messenger == null) {
                messenger = new Messenger(new HandlerC44861L8z(new ComponentName(this, getClass()), Looper.getMainLooper(), this));
                this.A00 = messenger;
            }
        }
        return messenger.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -1748514931);
        int iA04 = C0DX.A04(1901157359);
        super.onCreate();
        C0DX.A0A(-288689926, iA04);
        AbstractC07770Ce.A02(-1654911561, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        ExecutorService executorServiceNewFixedThreadPool;
        int iA04 = C0DX.A04(-2049527650);
        super.onDestroy();
        synchronized (this) {
            executorServiceNewFixedThreadPool = this.A01;
            if (executorServiceNewFixedThreadPool == null) {
                executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new L9A());
                this.A01 = executorServiceNewFixedThreadPool;
            }
        }
        if (executorServiceNewFixedThreadPool != null) {
            List<Runnable> listShutdownNow = executorServiceNewFixedThreadPool.shutdownNow();
            if (!listShutdownNow.isEmpty()) {
                C18960nH.A0N("GcmTaskService", "Shutting down, but not all tasks are finished executing. Remaining: %d", AnonymousClass001.A1Z(listShutdownNow.size()));
            }
        }
        C0DX.A0A(96572628, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int i3;
        boolean zBooleanValue;
        String string;
        OGI ogiA00;
        int iA01 = AbstractC07770Ce.A01(this, -1794414635);
        int iA04 = C0DX.A04(-359466611);
        try {
            super.onStartCommand(intent, i, i2);
            if (intent == null) {
                A01(i2);
                C0DX.A0A(-812906177, iA04);
                i3 = -1436985591;
            } else {
                String action = intent.getAction();
                if ("com.google.android.gms.gcm.ACTION_TASK_READY".equals(action)) {
                    Bundle extras = intent.getExtras();
                    if (extras == null) {
                        C18960nH.A0E("GcmTaskService", "Null Intent passed, terminating");
                    } else {
                        Bundle bundleA0G = C18N.A0G();
                        Parcel parcelObtain = Parcel.obtain();
                        extras.writeToParcel(parcelObtain, 0);
                        parcelObtain.setDataPosition(0);
                        try {
                            Pair pairCreate = null;
                            if (parcelObtain.readInt() > 0 && parcelObtain.readInt() == 1279544898) {
                                int i4 = parcelObtain.readInt();
                                int i5 = 0;
                                C49197Njb c49197Njb = null;
                                while (true) {
                                    if (i5 < i4) {
                                        synchronized (C47488Mix.class) {
                                            if (C47488Mix.A00 == null) {
                                                Bundle bundleA0G2 = C18N.A0G();
                                                bundleA0G2.putString("key", "value");
                                                parcelObtain = Parcel.obtain();
                                                bundleA0G2.writeToParcel(parcelObtain, 0);
                                                parcelObtain.setDataPosition(0);
                                                try {
                                                    try {
                                                    } catch (RuntimeException e) {
                                                        AbstractC19000nL.A04("GooglePlayCallbackExtractor", "Failed to determine if keys should be read as strings", e);
                                                        C47488Mix.A00 = Boolean.FALSE;
                                                    }
                                                    if (parcelObtain.readInt() <= 0 || parcelObtain.readInt() != 1279544898 || parcelObtain.readInt() != 1) {
                                                        IllegalStateException illegalStateException = new IllegalStateException();
                                                        throw illegalStateException;
                                                    }
                                                    C47488Mix.A00 = Boolean.valueOf("key".equals(parcelObtain.readString()));
                                                } finally {
                                                }
                                            }
                                            zBooleanValue = C47488Mix.A00.booleanValue();
                                        }
                                        if (zBooleanValue) {
                                            string = parcelObtain.readString();
                                        } else {
                                            Object value = parcelObtain.readValue(null);
                                            if (value instanceof String) {
                                                string = (String) value;
                                            } else {
                                                C18960nH.A0F("GooglePlayCallbackExtractor", "Bad callback received, terminating");
                                                i5++;
                                            }
                                        }
                                        if (string == null) {
                                            continue;
                                        } else if (c49197Njb != null || !"callback".equals(string)) {
                                            Object value2 = parcelObtain.readValue(null);
                                            if (value2 instanceof String) {
                                                bundleA0G.putString(string, (String) value2);
                                            } else if (value2 instanceof Boolean) {
                                                bundleA0G.putBoolean(string, AnonymousClass001.A1U(value2));
                                            } else if (value2 instanceof Integer) {
                                                bundleA0G.putInt(string, ((Integer) value2).intValue());
                                            } else if (value2 instanceof ArrayList) {
                                                bundleA0G.putParcelableArrayList(string, (ArrayList) value2);
                                            } else if (value2 instanceof Bundle) {
                                                bundleA0G.putBundle(string, (Bundle) value2);
                                            } else if (value2 instanceof Parcelable) {
                                                bundleA0G.putParcelable(string, (Parcelable) value2);
                                            }
                                        } else {
                                            if (parcelObtain.readInt() != 4) {
                                                C18960nH.A0F("GooglePlayCallbackExtractor", "Bad callback received, terminating");
                                                break;
                                            }
                                            if (!"com.google.android.gms.gcm.PendingCallback".equals(parcelObtain.readString())) {
                                                C18960nH.A0F("GooglePlayCallbackExtractor", "Bad callback received, terminating");
                                                break;
                                            }
                                            IBinder strongBinder = parcelObtain.readStrongBinder();
                                            c49197Njb = new C49197Njb();
                                            c49197Njb.A00 = strongBinder;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        }
                                        i5++;
                                    } else if (c49197Njb == null) {
                                        C18960nH.A0F("GooglePlayCallbackExtractor", "No callback received, terminating");
                                    } else {
                                        pairCreate = Pair.create(c49197Njb, bundleA0G);
                                    }
                                }
                            } else {
                                C18960nH.A0F("GooglePlayCallbackExtractor", "No callback received, terminating");
                            }
                            if (pairCreate != null) {
                                InterfaceC50448OTd interfaceC50448OTd = (InterfaceC50448OTd) pairCreate.first;
                                Bundle bundle = (Bundle) pairCreate.second;
                                String string2 = bundle.getString(FalcoACSProvider.TAG);
                                if (string2 != null && (ogiA00 = A00(bundle.getBundle(Location.EXTRAS), this, interfaceC50448OTd, string2)) != null) {
                                    ogiA00.A01();
                                }
                            }
                        } finally {
                        }
                    }
                } else if (!"com.google.android.gms.gcm.SERVICE_ACTION_INITIALIZE".equals(action)) {
                    C18960nH.A0E("GcmTaskService", "Unknown action received, terminating");
                }
                A01(i2);
                C0DX.A0A(1710363818, iA04);
                i3 = 155892917;
            }
            AbstractC07770Ce.A03(i3, iA01);
            return 2;
        } catch (Throwable th) {
            A01(i2);
            C0DX.A0A(-543721098, iA04);
            AbstractC07770Ce.A03(467504962, iA01);
            throw th;
        }
    }
}
