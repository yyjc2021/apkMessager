package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass095;
import p000X.C07F;
import p000X.C0G5;
import p000X.C0RU;
import p000X.C0SC;
import p000X.C0SG;
import p000X.C0SH;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C24750yX;

/* loaded from: classes.dex */
public class LifecycleRegistry extends Lifecycle {
    public static final Companion Companion = new Companion();
    public final C0WC _currentStateFlow;
    public int addingObserverCounter;
    public final boolean enforceMainThread;
    public boolean handlingEvent;
    public final WeakReference lifecycleOwner;
    public boolean newEventOccurred;
    public C0SH observerMap;
    public ArrayList parentStates;
    public Lifecycle.State state;

    public final class Companion {
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0031  */
    @Override // androidx.lifecycle.Lifecycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addObserver(LifecycleObserver lifecycleObserver) {
        LifecycleOwner lifecycleOwner;
        boolean z;
        Lifecycle.Event event;
        C24750yX.A0G(lifecycleObserver, 0);
        enforceMainThreadIfNeeded("addObserver");
        Lifecycle.State state = this.state;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        ObserverWithState observerWithState = new ObserverWithState(lifecycleObserver, state2);
        if (this.observerMap.A02(lifecycleObserver, observerWithState) != null || (lifecycleOwner = (LifecycleOwner) this.lifecycleOwner.get()) == null) {
            return;
        }
        if (this.addingObserverCounter == 0) {
            z = this.handlingEvent;
        }
        Lifecycle.State stateCalculateTargetState = calculateTargetState(lifecycleObserver);
        this.addingObserverCounter++;
        while (observerWithState.state.compareTo(stateCalculateTargetState) < 0 && this.observerMap.A00.containsKey(lifecycleObserver)) {
            Lifecycle.State state3 = observerWithState.state;
            this.parentStates.add(state3);
            C24750yX.A0G(state3, 0);
            int iOrdinal = state3.ordinal();
            if (iOrdinal == 2) {
                event = Lifecycle.Event.ON_START;
            } else if (iOrdinal == 3) {
                event = Lifecycle.Event.ON_RESUME;
            } else {
                if (iOrdinal != 1) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("no event up from ");
                    throw AnonymousClass001.A0P(AnonymousClass001.A0b(observerWithState.state, sbA0k));
                }
                event = Lifecycle.Event.ON_CREATE;
            }
            observerWithState.dispatchEvent(lifecycleOwner, event);
            this.parentStates.remove(r1.size() - 1);
            stateCalculateTargetState = calculateTargetState(lifecycleObserver);
        }
        if (!z) {
            sync();
        }
        this.addingObserverCounter--;
    }

    public void handleLifecycleEvent(Lifecycle.Event event) {
        C24750yX.A0G(event, 0);
        enforceMainThreadIfNeeded("handleLifecycleEvent");
        moveToState(event.getTargetState());
    }

    @Override // androidx.lifecycle.Lifecycle
    public void removeObserver(LifecycleObserver lifecycleObserver) {
        C24750yX.A0G(lifecycleObserver, 0);
        enforceMainThreadIfNeeded("removeObserver");
        this.observerMap.A01(lifecycleObserver);
    }

    public final class ObserverWithState {
        public LifecycleEventObserver lifecycleObserver;
        public Lifecycle.State state;

        public ObserverWithState(LifecycleObserver lifecycleObserver, Lifecycle.State state) {
            C24750yX.A0G(state, 2);
            this.lifecycleObserver = Lifecycling.lifecycleEventObserver(lifecycleObserver);
            this.state = state;
        }

        public final void dispatchEvent(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Lifecycle.State targetState = event.getTargetState();
            Lifecycle.State state = this.state;
            C24750yX.A0G(state, 0);
            if (targetState.compareTo(state) < 0) {
                state = targetState;
            }
            this.state = state;
            this.lifecycleObserver.onStateChanged(lifecycleOwner, event);
            this.state = targetState;
        }
    }

    private final Lifecycle.State calculateTargetState(LifecycleObserver lifecycleObserver) {
        ObserverWithState observerWithState;
        HashMap map = this.observerMap.A00;
        C07F c07f = map.containsKey(lifecycleObserver) ? ((C07F) map.get(lifecycleObserver)).A01 : null;
        Lifecycle.State state = null;
        Lifecycle.State state2 = (c07f == null || (observerWithState = (ObserverWithState) c07f.getValue()) == null) ? null : observerWithState.state;
        if (!this.parentStates.isEmpty()) {
            state = (Lifecycle.State) this.parentStates.get(r1.size() - 1);
        }
        Lifecycle.State state3 = this.state;
        C24750yX.A0G(state3, 0);
        if (state2 != null && state2.compareTo(state3) < 0) {
            state3 = state2;
        }
        return (state == null || state.compareTo(state3) >= 0) ? state3 : state;
    }

    private final void enforceMainThreadIfNeeded(String str) {
        if (this.enforceMainThread && !C0SC.A00().A03()) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("Method ", str, " must be called on the main thread"));
        }
    }

    private final void moveToState(Lifecycle.State state) {
        Lifecycle.State state2 = this.state;
        if (state2 != state) {
            Object obj = this.lifecycleOwner.get();
            C24750yX.A0G(state2, 1);
            if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("State must be at least '");
                sbA0k.append(Lifecycle.State.CREATED);
                sbA0k.append("' to be moved to '");
                sbA0k.append(state);
                throw AnonymousClass001.A0P(AnonymousClass001.A0Z(obj, "' in component ", sbA0k));
            }
            Lifecycle.State state3 = Lifecycle.State.DESTROYED;
            if (state2 == state3 && state2 != state) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("State is '");
                sbA0k2.append(state3);
                sbA0k2.append("' and cannot be moved to `");
                sbA0k2.append(state);
                throw AnonymousClass001.A0P(AnonymousClass001.A0Z(obj, "` in component ", sbA0k2));
            }
            this.state = state;
            if (this.handlingEvent || this.addingObserverCounter != 0) {
                this.newEventOccurred = true;
                return;
            }
            this.handlingEvent = true;
            sync();
            this.handlingEvent = false;
            if (this.state == state3) {
                this.observerMap = new C0SH();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0173 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void sync() {
        Lifecycle.Event event;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.lifecycleOwner.get();
        if (lifecycleOwner == null) {
            throw AnonymousClass001.A0P("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        loop0: while (true) {
            C0SH c0sh = this.observerMap;
            boolean z = true;
            if (((C0SG) c0sh).A00 != 0) {
                C07F c07f = c0sh.A02;
                if (c07f == null) {
                    break;
                }
                Lifecycle.State state = ((ObserverWithState) c07f.getValue()).state;
                C07F c07f2 = c0sh.A01;
                if (c07f2 == null) {
                    break;
                }
                Lifecycle.State state2 = ((ObserverWithState) c07f2.getValue()).state;
                if (state != state2 || this.state != state2) {
                    z = false;
                }
                this.newEventOccurred = false;
                if (!z) {
                }
            } else {
                this.newEventOccurred = false;
                if (!z) {
                    this._currentStateFlow.D60(this.state);
                    return;
                }
                Lifecycle.State state3 = this.state;
                C07F c07f3 = c0sh.A02;
                C24750yX.A0F(c07f3);
                if (state3.compareTo(((ObserverWithState) c07f3.getValue()).state) < 0) {
                    C0SH c0sh2 = this.observerMap;
                    C07F c07f4 = c0sh2.A01;
                    C07F c07f5 = c0sh2.A02;
                    C0G5 c0g5 = new C0G5();
                    c0g5.A00 = c07f5;
                    c0g5.A01 = c07f4;
                    c0sh2.A03.put(c0g5, false);
                    while (c0g5.hasNext() && !this.newEventOccurred) {
                        Map.Entry entry = (Map.Entry) c0g5.next();
                        if (entry == null) {
                            break loop0;
                        }
                        Object key = entry.getKey();
                        ObserverWithState observerWithState = (ObserverWithState) entry.getValue();
                        while (observerWithState.state.compareTo(this.state) > 0 && !this.newEventOccurred && this.observerMap.A00.containsKey(key)) {
                            Lifecycle.Event eventDownFrom = Lifecycle.Event.Companion.downFrom(observerWithState.state);
                            if (eventDownFrom == null) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("no event down from ");
                                throw AnonymousClass001.A0P(AnonymousClass001.A0b(observerWithState.state, sbA0k));
                            }
                            this.parentStates.add(eventDownFrom.getTargetState());
                            observerWithState.dispatchEvent(lifecycleOwner, eventDownFrom);
                            this.parentStates.remove(r1.size() - 1);
                        }
                    }
                }
                C07F c07f6 = this.observerMap.A01;
                if (!this.newEventOccurred && c07f6 != null && this.state.compareTo(((ObserverWithState) c07f6.getValue()).state) > 0) {
                    C0SH c0sh3 = this.observerMap;
                    AnonymousClass095 anonymousClass095 = new AnonymousClass095(c0sh3);
                    c0sh3.A03.put(anonymousClass095, false);
                    while (anonymousClass095.hasNext() && !this.newEventOccurred) {
                        Map.Entry entry2 = (Map.Entry) anonymousClass095.next();
                        Object key2 = entry2.getKey();
                        ObserverWithState observerWithState2 = (ObserverWithState) entry2.getValue();
                        while (observerWithState2.state.compareTo(this.state) < 0 && !this.newEventOccurred && this.observerMap.A00.containsKey(key2)) {
                            Lifecycle.State state4 = observerWithState2.state;
                            this.parentStates.add(state4);
                            C24750yX.A0G(state4, 0);
                            int iOrdinal = state4.ordinal();
                            if (iOrdinal == 2) {
                                event = Lifecycle.Event.ON_START;
                            } else if (iOrdinal == 3) {
                                event = Lifecycle.Event.ON_RESUME;
                            } else {
                                if (iOrdinal != 1) {
                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                    sbA0k2.append("no event up from ");
                                    throw AnonymousClass001.A0P(AnonymousClass001.A0b(observerWithState2.state, sbA0k2));
                                }
                                event = Lifecycle.Event.ON_CREATE;
                            }
                            observerWithState2.dispatchEvent(lifecycleOwner, event);
                            this.parentStates.remove(r1.size() - 1);
                        }
                    }
                }
            }
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    @Override // androidx.lifecycle.Lifecycle
    public Lifecycle.State getCurrentState() {
        return this.state;
    }

    public void setCurrentState(Lifecycle.State state) {
        enforceMainThreadIfNeeded("setCurrentState");
        moveToState(state);
    }

    public LifecycleRegistry(LifecycleOwner lifecycleOwner, boolean z) {
        this.enforceMainThread = z;
        this.observerMap = new C0SH();
        Lifecycle.State state = Lifecycle.State.INITIALIZED;
        this.state = state;
        this.parentStates = new ArrayList();
        this.lifecycleOwner = new WeakReference(lifecycleOwner);
        this._currentStateFlow = new C0VW(state);
    }

    public LifecycleRegistry(LifecycleOwner lifecycleOwner) {
        this(lifecycleOwner, true);
    }
}
