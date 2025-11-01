package p000X;

import android.app.Application;
import com.meta.metaai.imagine.creation.impl.data.EmuFlashRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JYL {
    public int A00;
    public final EmuFlashRepository A01;
    public final JR4 A02;
    public final C0WC A03;
    public final C0WF A04;
    public final Application A05;
    public final C42000JtW A06;
    public final ImagineNetworkService A07;
    public final ConcurrentLinkedQueue A08;
    public final C4D0 A09;

    public JYL(Application application, C42000JtW c42000JtW, ImageAspectRatio imageAspectRatio, ImagineNetworkService imagineNetworkService, C4D0 c4d0) {
        C18P.A1I(application, imagineNetworkService);
        C24750yX.A0G(c42000JtW, 5);
        this.A05 = application;
        this.A07 = imagineNetworkService;
        this.A09 = c4d0;
        this.A06 = c42000JtW;
        C39486Ipp c39486Ipp = new C39486Ipp();
        EmuFlashRepository emuFlashRepository = new EmuFlashRepository();
        emuFlashRepository.A00 = application;
        emuFlashRepository.A04 = imagineNetworkService;
        emuFlashRepository.A03 = imageAspectRatio;
        emuFlashRepository.A01 = c42000JtW;
        emuFlashRepository.A02 = c39486Ipp;
        application.registerComponentCallbacks(c39486Ipp);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = emuFlashRepository;
        this.A02 = new JR4();
        this.A00 = AbstractC066207a.A03(AbstractC08010Dg.A00, new C066307b(0, 2147483646));
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A03 = c0vwA00;
        this.A04 = c0vwA00;
        this.A08 = new ConcurrentLinkedQueue();
    }

    public final void A00() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.A08;
            if (concurrentLinkedQueue.isEmpty()) {
                this.A00 = AbstractC066207a.A03(AbstractC08010Dg.A00, new C066307b(0, 2147483646));
                this.A03.D60(null);
                this.A01.A02.A00.evictAll();
                return;
            }
            ((InterfaceC880948m) concurrentLinkedQueue.remove()).ADv(null);
        }
    }

    public final void A01(String str, String str2) {
        if (AbstractC18130li.A0Q(str)) {
            A00();
            return;
        }
        if (str.length() >= 7) {
            int i = this.A00;
            C40319J9o c40319J9o = new C40319J9o();
            c40319J9o.A01 = str;
            c40319J9o.A00 = i;
            c40319J9o.A02 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C39486Ipp c39486Ipp = this.A01.A02;
            C40318J9n c40318J9n = (C40318J9n) c39486Ipp.A00.get(c40319J9o);
            if (c40318J9n != null) {
                if (!c40318J9n.A01.isRecycled()) {
                    while (!AbstractC22355AkG.A1a(c40318J9n, this.A03)) {
                    }
                    JR4 jr4 = this.A02;
                    int iIncrementAndGet = jr4.A01.incrementAndGet();
                    AtomicInteger atomicInteger = jr4.A00;
                    if (iIncrementAndGet > atomicInteger.get()) {
                        atomicInteger.set(iIncrementAndGet);
                        return;
                    }
                    return;
                }
                c39486Ipp.A00.remove(c40319J9o);
            }
            C4D0 c4d0 = this.A09;
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            this.A08.add(AbstractC22353AkE.A16(C8RU.A01, new C43332KdZ(this, c40319J9o, (InterfaceC09350Kg) null), c4d0));
        }
    }
}
