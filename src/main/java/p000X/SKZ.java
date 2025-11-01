package p000X;

import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioTransport;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy;

/* loaded from: classes11.dex */
public final class SKZ extends AudioStateManagerProxy {
    public TFD A00;

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public boolean builtInAecIsAvailable() {
        return this.A00.A03.builtInAecIsAvailable();
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public boolean builtInAgcIsAvailable() {
        return this.A00.A03.builtInAgcIsAvailable();
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public boolean builtInNsIsAvailable() {
        return this.A00.A03.builtInNsIsAvailable();
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void enableBuiltInAec(boolean z) {
        TFD tfd = this.A00;
        tfd.A05.execute(new Tv3(tfd, z));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void enableBuiltInAgc(boolean z) {
        TFD tfd = this.A00;
        tfd.A05.execute(new Tv4(tfd, z));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void enableBuiltInNs(boolean z) {
        TFD tfd = this.A00;
        tfd.A05.execute(new Tv5(tfd, z));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void initPlayout() {
        TFD tfd = this.A00;
        tfd.A05.execute(new RunnableC59604Ttj(tfd));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void initRecording() {
        TFD tfd = this.A00;
        tfd.A05.execute(new RunnableC59605Ttk(tfd));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public boolean isPlaying() {
        return this.A00.A03.isPlaying();
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public boolean isRecording() {
        return this.A00.A03.isRecording();
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void notifyMicrophoneMute(boolean z) {
        TFD tfd = this.A00;
        tfd.A05.execute(new Tv6(tfd, z));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void releasePlayout() {
        TFD tfd = this.A00;
        tfd.A05.execute(new RunnableC59606Ttl(tfd));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void releaseRecording() {
        TFD tfd = this.A00;
        tfd.A05.execute(new RunnableC59607Ttm(tfd));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void setTransport(AppDrivenAudioTransport appDrivenAudioTransport) {
        C24750yX.A0G(appDrivenAudioTransport, 0);
        TFD tfd = this.A00;
        tfd.A05.execute(new RunnableC59672Tv2(tfd, appDrivenAudioTransport));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void startPlayout() {
        TFD tfd = this.A00;
        tfd.A05.execute(new RunnableC59608Ttn(tfd));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void startRecording() {
        TFD tfd = this.A00;
        tfd.A05.execute(new RunnableC59609Tto(tfd));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void stopPlayout() {
        TFD tfd = this.A00;
        tfd.A05.execute(new RunnableC59610Ttp(tfd));
    }

    @Override // com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy
    public void stopRecording() {
        TFD tfd = this.A00;
        tfd.A05.execute(new RunnableC59611Ttq(tfd));
    }
}
