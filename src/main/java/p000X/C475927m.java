package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.msys.customaudience.MsysNotesCustomAudienceFetcher;
import com.facebook.presence.note.msys.customaudience.MsysNotesCustomAudienceMutator;
import com.facebook.presence.note.msys.fetcher.MsysNotesFetcher;
import com.facebook.presence.note.msys.mutator.MsysNotesMutator;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.27m */
/* loaded from: classes2.dex */
public final class C475927m implements EB7 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Set A05;
    public final ReentrantReadWriteLock A06;
    public final FbUserSession A07;
    public final InterfaceC76223ei A08;

    public C475927m(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A07 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68414);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 100684);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 83264);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 83265);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66117);
        this.A06 = new ReentrantReadWriteLock();
        this.A05 = new LinkedHashSet();
        this.A08 = new C62622sW(this, 16);
    }

    @Override // p000X.EB7
    public void ANa(long j) {
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(((MsysNotesMutator) C273418w.A0D(this.A04)).A02);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C56245Ryu(14, j, mailboxFeature, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    @Override // p000X.EB7
    public Object ANc(FbUserSession fbUserSession, Note note, InterfaceC09350Kg interfaceC09350Kg) {
        return ((MsysNotesMutator) C273418w.A0D(this.A04)).A01(interfaceC09350Kg, note.A05);
    }

    @Override // p000X.EB7
    public Object ATX(NotesAudienceListType notesAudienceListType, InterfaceC09350Kg interfaceC09350Kg) {
        return ((MsysNotesCustomAudienceFetcher) C273418w.A0D(this.A00)).A00(notesAudienceListType, interfaceC09350Kg);
    }

    @Override // p000X.EB7
    public Object ATj(InterfaceC09350Kg interfaceC09350Kg, long j) {
        return ((MsysNotesFetcher) C273418w.A0D(this.A03)).A07(interfaceC09350Kg, j);
    }

    @Override // p000X.EB7
    public Object ATk(InterfaceC09350Kg interfaceC09350Kg, long j) {
        return ((MsysNotesFetcher) C273418w.A0D(this.A03)).A08(interfaceC09350Kg, j);
    }

    @Override // p000X.EB7
    public Object ATl(InterfaceC09350Kg interfaceC09350Kg) {
        return ((MsysNotesFetcher) this.A03.A00.get()).A06(interfaceC09350Kg);
    }

    @Override // p000X.EB7
    public Object ATm(InterfaceC09350Kg interfaceC09350Kg) {
        return C0Es.A00;
    }

    @Override // p000X.EB7
    public Note B2P(Long l) {
        MsysNotesFetcher msysNotesFetcher = (MsysNotesFetcher) this.A03.A00.get();
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        C56672gK c56672gK = (C56672gK) msysNotesFetcher.A03.A00.get();
        ReentrantReadWriteLock.ReadLock lock = c56672gK.A01.readLock();
        lock.lock();
        try {
            return (Note) c56672gK.A00.get(Long.valueOf(jLongValue));
        } finally {
            lock.unlock();
        }
    }

    @Override // p000X.EB7
    public void CmL(HOJ hoj) {
        int readHoldCount;
        C24750yX.A0G(hoj, 0);
        ReentrantReadWriteLock reentrantReadWriteLock = this.A06;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Set set = this.A05;
            boolean zIsEmpty = set.isEmpty();
            set.add(hoj);
            if (zIsEmpty) {
                MsysNotesFetcher msysNotesFetcher = (MsysNotesFetcher) this.A03.A00.get();
                InterfaceC76223ei interfaceC76223ei = this.A08;
                C24750yX.A0G(interfaceC76223ei, 0);
                C4GJ mailboxProvider = ((C476027o) msysNotesFetcher.A06.A00.get()).getMailboxProvider();
                if (mailboxProvider == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                mailboxProvider.A09(new C22366AkS(interfaceC76223ei, 21));
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // p000X.EB7
    public Object D1o(EnumC81683qh enumC81683qh, C31740Erf c31740Erf, NotesAudienceControlType notesAudienceControlType, String str, InterfaceC09350Kg interfaceC09350Kg) {
        return ((MsysNotesMutator) C273418w.A0D(this.A04)).A00(enumC81683qh, c31740Erf, notesAudienceControlType, str, interfaceC09350Kg);
    }

    @Override // p000X.EB7
    public Object D1p(EnumC25957CLd enumC25957CLd, String str, InterfaceC09350Kg interfaceC09350Kg, long j) {
        try {
            MsysNotesMutator msysNotesMutator = (MsysNotesMutator) C273418w.A0D(this.A04);
            C24750yX.A0G(enumC25957CLd, 2);
            C476027o c476027o = (C476027o) C273418w.A0D(msysNotesMutator.A02);
            int iOrdinal = enumC25957CLd.ordinal();
            int i = 1;
            if (iOrdinal != 2 && iOrdinal != 0) {
                if (iOrdinal != 3 && iOrdinal != 1) {
                    throw C18N.A16();
                }
                i = 2;
            }
            c476027o.A01(str, i, j);
        } catch (Exception e) {
            ((AnonymousClass214) C273418w.A0D(this.A02)).A01("MsysNotesRepository", "Failed to set note interaction", e);
        }
        return C0Es.A00;
    }

    @Override // p000X.EB7
    public void DGu(HOJ hoj) {
        int readHoldCount;
        C24750yX.A0G(hoj, 0);
        ReentrantReadWriteLock reentrantReadWriteLock = this.A06;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Set set = this.A05;
            if (set.remove(hoj) && set.isEmpty()) {
                MsysNotesFetcher msysNotesFetcher = (MsysNotesFetcher) this.A03.A00.get();
                InterfaceC76223ei interfaceC76223ei = this.A08;
                C24750yX.A0G(interfaceC76223ei, 0);
                C4GJ mailboxProvider = ((C476027o) msysNotesFetcher.A06.A00.get()).getMailboxProvider();
                if (mailboxProvider == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                mailboxProvider.A09(new C22366AkS(interfaceC76223ei, 22));
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // p000X.EB7
    public Object DHr(NotesAudienceListType notesAudienceListType, ImmutableList immutableList, InterfaceC09350Kg interfaceC09350Kg) {
        return ((MsysNotesCustomAudienceMutator) C273418w.A0D(this.A01)).A00(notesAudienceListType, immutableList, interfaceC09350Kg);
    }
}
