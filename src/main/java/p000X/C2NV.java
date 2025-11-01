package p000X;

import com.facebook.mqtt.service.MqttPublishListener;
import com.facebook.proxygen.LigerSamplePolicy;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.2NV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2NV {
    public static final AtomicInteger A06 = new AtomicInteger(0);
    public InterfaceC76563fY A00;
    public String A02;
    public final C32081Xy A03;
    public final ReentrantReadWriteLock A05 = new ReentrantReadWriteLock();
    public final LinkedList A04 = new LinkedList();
    public boolean A01 = true;

    public C2NV(C32081Xy c32081Xy) {
        this.A03 = c32081Xy;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:2:0x0000, B:5:0x0012, B:8:0x0020, B:10:0x0028, B:11:0x0034, B:13:0x003c, B:21:0x0082, B:23:0x0090, B:24:0x0093, B:25:0x0094, B:14:0x0046, B:16:0x004a, B:18:0x005f, B:19:0x0062, B:20:0x0078), top: B:31:0x0000, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A00(MqttPublishListener mqttPublishListener, EnumC58182j6 enumC58182j6, String str, String str2, byte[] bArr) {
        final C3SY c3sy;
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = this.A05;
            reentrantReadWriteLock.readLock().lock();
            int iPublish = -1;
            if (!this.A01) {
                C18960nH.A0F("MqttXplatPublisher", AbstractC10760Rg.A0Z("Publisher is disabled for msg to ", str));
            } else if (str2 != null) {
                String str3 = this.A02;
                if (str2.equals(str3)) {
                    InterfaceC76563fY interfaceC76563fY = this.A00;
                    if (interfaceC76563fY == null) {
                        AnonymousClass001.A1M(reentrantReadWriteLock);
                        reentrantReadWriteLock.writeLock().lock();
                        try {
                            InterfaceC76563fY interfaceC76563fY2 = this.A00;
                            if (interfaceC76563fY2 == null) {
                                c3sy = new C3SY(mqttPublishListener, this, enumC58182j6, str, bArr, A06.incrementAndGet());
                                LinkedList linkedList = this.A04;
                                if (linkedList.size() >= 100) {
                                    linkedList.poll();
                                }
                                linkedList.offer(c3sy);
                                c3sy.A00.set(true);
                                this.A03.A01(new Runnable() { // from class: X.3YN
                                    public static final String __redex_internal_original_name = "Publisher$addTask$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C3SY c3sy2 = c3sy;
                                        if (c3sy2.A00.compareAndSet(true, false)) {
                                            C2NV c2nv = this;
                                            try {
                                                ReentrantReadWriteLock reentrantReadWriteLock2 = c2nv.A05;
                                                reentrantReadWriteLock2.writeLock().lock();
                                                c2nv.A04.remove(c3sy2);
                                                AnonymousClass001.A1L(reentrantReadWriteLock2);
                                                c3sy2.onTimeout(c3sy2.A01, false);
                                            } catch (Throwable th) {
                                                AnonymousClass001.A1L(c2nv.A05);
                                                throw th;
                                            }
                                        }
                                    }
                                }, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                            } else {
                                c3sy = new C3SY(null, this, enumC58182j6, str, bArr, interfaceC76563fY2.publish(str, bArr, enumC58182j6, mqttPublishListener));
                            }
                            AnonymousClass001.A1L(reentrantReadWriteLock);
                            reentrantReadWriteLock.readLock().lock();
                            iPublish = c3sy.A01;
                        } catch (Throwable th) {
                            AnonymousClass001.A1L(reentrantReadWriteLock);
                            throw th;
                        }
                    } else {
                        iPublish = interfaceC76563fY.publish(str, bArr, enumC58182j6, mqttPublishListener);
                    }
                } else {
                    C18960nH.A0F("MqttXplatPublisher", AbstractC10760Rg.A0x("The target user id ", str2, " doesn't match the client's user id ", str3));
                }
            }
            reentrantReadWriteLock.readLock().unlock();
            return iPublish;
        } catch (Throwable th2) {
            AnonymousClass001.A1M(this.A05);
            throw th2;
        }
    }

    @NeverInline
    public final void A01() {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = this.A05;
            reentrantReadWriteLock.writeLock().lock();
            this.A00 = null;
            this.A02 = null;
            AnonymousClass001.A1L(reentrantReadWriteLock);
        } catch (Throwable th) {
            AnonymousClass001.A1L(this.A05);
            throw th;
        }
    }

    public final void A02(InterfaceC76563fY interfaceC76563fY, String str) {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = this.A05;
            reentrantReadWriteLock.writeLock().lock();
            this.A00 = interfaceC76563fY;
            this.A02 = str;
            while (true) {
                LinkedList linkedList = this.A04;
                if (linkedList.isEmpty()) {
                    reentrantReadWriteLock.writeLock().unlock();
                    return;
                }
                C3SY c3sy = (C3SY) linkedList.poll();
                if (c3sy != null && !c3sy.A04.get() && c3sy.A00.compareAndSet(true, false) && interfaceC76563fY.publish(c3sy.A03, c3sy.A05, c3sy.A02, c3sy) == -1) {
                    c3sy.onFailure(0, 0);
                }
            }
        } catch (Throwable th) {
            AnonymousClass001.A1L(this.A05);
            throw th;
        }
    }
}
